package com.kontron.qdw.ui.converter;

import com.kontron.qdw.dto.material.MaterialListDTO;
import com.kontron.qdw.ui.dialog.EditMaterialNumberSetDialog;

import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.inject.Inject;
import jakarta.inject.Named;

/**
 * Converter für MaterialTypeListDTO nach MatNr, speziell für den EditMaterialNumberSetDialog, der die gelesenen Daten cached.
 * Nach jeder Filterung der picklist wird jeder einzelne Wert der source in der Datenbank abgefragt, was man sich mit dem Cache spart.
 */
@Named("materialTypeListDTOEditMatNrSetConverter")
@RequestScoped
public class MaterialTypeListDTOEditMatNrSetConverter implements Converter<MaterialListDTO> {

    private static final String NON_BREAKING_SPACE = "&nbsp;";
    private final EditMaterialNumberSetDialog dialog;

    public MaterialTypeListDTOEditMatNrSetConverter() {
        dialog = null;
    }

    @Inject
    public MaterialTypeListDTOEditMatNrSetConverter(EditMaterialNumberSetDialog dialog) {
        this.dialog = dialog;
    }

    /** html -> java */
    @Override
    public MaterialListDTO getAsObject(FacesContext context, UIComponent component, String htmlValue) {
        if (htmlValue == null || htmlValue.isEmpty() || htmlValue.equals(NON_BREAKING_SPACE)) {
            return null;
        }

        return dialog.getMatDtoFromCache(htmlValue);
    }

    /** java -> html */
    @Override
    public String getAsString(FacesContext facesContext, UIComponent component, MaterialListDTO dto) {
        if (dto == null || dto.getMaterialNumber() == null) {
            return "";
        }
        return String.valueOf(dto.getMaterialNumber());
    }

}
