package org.example.almacen.dataBase;


import org.example.almacen.config.Config;
import org.jdbi.v3.core.Jdbi;
import org.jdbi.v3.sqlobject.SqlObjectPlugin;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.stream.Collectors;



public class JdbiManager {

    private static JdbiManager instance;
    private final Jdbi jdbi;
    private  final Logger log = (Logger) LoggerFactory.getLogger(JdbiManager.class);

    public JdbiManager() throws IOException{
        log.info("Creando instancia de JdbiManger y configuracion y JDBI");
    }



}
