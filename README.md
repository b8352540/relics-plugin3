# RelicsPlugin

Plugin Spigot/Paper que adiciona o comando `/relics` (aliases: `/reliquias`, `/relíquias`),
abrindo um menu (baú virtual) com 7 relíquias mágicas.

## Como compilar

Pré-requisitos: **JDK 17+** e **Maven**, com acesso à internet (para baixar o Spigot API
via BuildTools/repositório do SpigotMC).

```bash
cd relics-plugin
mvn clean package
```

O `.jar` final ficará em `target/relics-plugin.jar`. Coloque-o na pasta `plugins/` do seu
servidor Spigot/Paper **1.21.x** e reinicie.

> O `pom.xml` já aponta para o repositório de snapshots do SpigotMC e usa a versão
> `1.21.1-R0.1-SNAPSHOT` da API. Se seu servidor for de outra versão, ajuste essa versão
> no `pom.xml` (e talvez precise gerar o jar da API localmente via BuildTools).

## Comando

- `/relics` — abre a GUI com as 7 relíquias, uma por slot, prontas para o jogador pegar.

## As 7 relíquias

| Relíquia | Categoria | Efeito | Cooldown / Gatilho |
|---|---|---|---|
| **Laço Florestal** (Lead, verde) | Movimento | Clique direito: lança um laço em um bloco a até 50 blocos. A direção é recalculada a cada tick durante o voo, então o jogador é puxado de verdade até bem perto do bloco (não perde força no meio do caminho). | 8s |
| **Clava Anciã** (Mace) | Combate | Ao acertar um golpe **enquanto está caindo**: usa a mesma fórmula de dano por queda do Mace vanilla do Minecraft (dano base + bônus proporcional aos blocos de queda — +4/bloco nos 3 primeiros, +2/bloco depois). Caindo de 10 blocos, dá o mesmo dano que uma clava real daria caindo de 10 blocos. O dano passa pela redução normal de armadura, como qualquer arma. | Sem cooldown próprio |
| **Lança do Vento** (Trident) | Combate | Ao acertar um golpe — **no corpo a corpo ou arremessada** (funciona como um tridente/lança de verdade) — lança o alvo para cima (~20 blocos, dependendo de resistência a knockback/gravidade) com partículas e som de carga de vento (Breeze). | Sem cooldown próprio |
| **Molde do Olho** (Ender Eye) | Utilidade | Clique direito: concede invisibilidade **de verdade** por 50 segundos — combina esconder o jogador da visão de outros clientes (`hidePlayer`/`showPlayer`) com o efeito de poção de Invisibilidade real, então também para de atrair mobs e dá o feedback visual (braços translúcidos) para quem usou. | 25s |
| **Coração da Fênix** (Totem of Undying) | Utilidade (bônus) | Passiva: ao receber um golpe que seria fatal, revive o jogador com metade da vida em vez de deixá-lo morrer, com efeito visual/sonoro de totem. Basta estar em qualquer slot do inventário. | 5 minutos |
| **Espada do Deserto** (Golden Sword) | Combate | A cada 5 golpes acertados: aplica Lentidão + Cegueira por 10 segundos no alvo. | A cada 5 golpes |
| **Enxada da Morte** (Iron Hoe) | Combate | Todo golpe causa dano equivalente a uma espada de ferro (a enxada normal do vanilla é fraca, então o dano é sobrescrito). A cada 10 golpes: aplica Veneno II por 4 segundos no alvo. | A cada 10 golpes |

## Detalhes técnicos

- Cada relíquia é identificada por um `PersistentDataContainer` (NBT customizado), não por
  nome/lore — então o item não pode ser falsificado por outro item com o mesmo nome.
- Os itens são `Unbreakable`, têm brilho de encantamento (oculto via `ItemFlag`) e lore
  explicando a habilidade.
- O menu (`/relics`) usa um `InventoryHolder` customizado (`RelicsMenuHolder`), com 27 slots
  (3 fileiras) para caber as 7 relíquias centralizadas na fileira do meio. O jogador pode
  retirar os itens livremente (clique ou shift-clique), mas não pode depositar itens de volta
  nele nem trocar via tecla de atalho (1–9), evitando bugs de duplicação.
- Cooldowns são gerenciados por jogador e por relíquia em memória (`CooldownManager`),
  zerados ao sair do servidor.
- A Lança do Vento escuta tanto golpes corpo a corpo (`Player` como damager) quanto acertos
  de um Trident arremessado (`Trident` como damager, verificando o atirador via
  `getShooter()`), então funciona igual a um tridente/lança de verdade.
- A Clava Anciã lê `Player#getFallDistance()` no momento do golpe para calcular o bônus de
  dano, e zera essa distância depois (assim como o Mace vanilla), evitando que o atacante
  também tome dano de queda ao aterrissar em seguida.
- Espada do Deserto e Enxada da Morte guardam um contador de golpes por jogador em memória
  (`Map<UUID, Integer>`), resetado sempre que o gatilho (5 ou 10 golpes) é atingido.

## Estrutura de arquivos

```
relics-plugin/
├── pom.xml
└── src/main/
    ├── resources/plugin.yml
    └── java/com/relics/
        ├── RelicsPlugin.java          (classe principal)
        ├── RelicsCommand.java         (comando /relics)
        ├── RelicsItems.java           (fábrica dos itens + NBT)
        ├── RelicType.java             (enum dos 7 tipos)
        ├── RelicsMenuHolder.java      (holder do inventário do menu)
        ├── CooldownManager.java       (cooldowns por jogador/relíquia)
        └── listeners/
            ├── GUIListener.java           (protege o menu contra depósito/duplicação)
            ├── RelicInteractListener.java (Laço Florestal + Molde do Olho)
            ├── RelicCombatListener.java   (Clava Anciã, Lança do Vento, Espada do Deserto, Enxada da Morte)
            └── PhoenixListener.java       (Coração da Fênix)
```
