package com.safgroup.SCreacionDeUsuarios.Services.serviceInterface;

import java.util.List;
import java.util.Optional;
import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.Area;
import net.safgroup.java_controlls.services.ICommonService;

public interface IAreaService extends ICommonService<Area> {

    public List<Area> listArea();

    public Optional<Area> buscarArea(String id);

    public Area guardarArea(Area dtoArea);

    public void deleteArea(String id);

    public Area updateArea(String id, Area dtoArea);

}
