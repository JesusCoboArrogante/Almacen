package org.example.almacen.dataBase;


import lombok.extern.java.Log;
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
        String url = Config.getInstance().getDatabaseUrl();
        boolean initTables = Config.getInstance().isDataInitTables();

        this.jdbi = Jdbi.create(url);
        jdbi.installPlugin(new SqlObjectPlugin());

        if (initTables){
            log.info("Inicializando tablas en la base de datos");
            executesSqlScriptFromResources("table.sql");
        }
    }

    static  synchronized  void resetForTest(){
        instance = null;
    }

    public static  synchronized  JdbiManager getInstance() throws IOException{
        if (instance == null){
            instance = new JdbiManager();
        }
        return instance;
    }

    private  void executesSqlScriptFromResources(String resourcePath) throws IOException{
        log.debug("Cargando el script desde recursos: " + resourcePath);
        try (InputStream is = getClass().getClassLoader().getResourceAsStream(resourcePath);
             BufferedReader reader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))){
            String script = reader.lines().collect(Collectors.joining("\n"));
            jdbi.useHandle(handle -> handle.createScript(script).execute());
        }catch (Exception e){
            log.error("Error al ejecutar el script SQL desde recursos: {}", resourcePath, e);
            log.error("Error: {}", e.getMessage());
        }
    }





}
