package co.edu.uniquindio.universidadbases.test;


import co.edu.uniquindio.universidadbases.dao.MunicipioDAO;

public class PruebaMunicipio {
    public static void main(String[] args) {
        MunicipioDAO dao = new MunicipioDAO();
        dao.listarMunicipios();
    }
}

