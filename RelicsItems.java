package com.relics;

/**
 * Identificadores únicos das 5 relíquias mágicas.
 * Armazenados no PersistentDataContainer de cada item para identificação segura,
 * independente de nome/lore (que o jogador não pode falsificar).
 */
public enum RelicType {

    LASSO_FLORESTAR("lasso_florestar"),
    CLAVA_ANCIA("clava_ancia"),
    LANCA_DO_VENTO("lanca_do_vento"),
    MOLDE_DO_OLHO("molde_do_olho"),
    CORACAO_DA_FENIX("coracao_da_fenix"),
    ESPADA_DO_DESERTO("espada_do_deserto"),
    ENXADA_DA_MORTE("enxada_da_morte");

    private final String id;

    RelicType(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public static RelicType fromId(String id) {
        for (RelicType type : values()) {
            if (type.id.equals(id)) {
                return type;
            }
        }
        return null;
    }
}
