package org.example.almacen.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;

import java.util.IllegalFormatCodePointException;
import java.util.Properties;
public class Config {

    private static Config instance;
    private static String resourceName = "config.properties";
    private static boolean focerIOExceptionForTest = false;
    private final Properties properties;
    private final Logger log = LoggerFactory.getLogger(Config.class);


    private Config() throws IOException{
        log.info("Creando la instacia de la clase Config.");
        this.properties = new Properties();

        try (InputStream input = getClass().getClassLoader().getResourceAsStream(resourceName)){
            if (focerIOExceptionForTest){
                throw new IOException("Exception forzar para test");
            }

            if (input == null){
                log.warn("No se encontro el archivo %s. Se usan valores por defectos".formatted(resourceName));
                setDefaults();
            }else {
                log.info("Se cargo el archivo de propiedades correctamente:{} ", resourceName);
                properties.load(input);
            }
        } catch (IOException ex){
            log.error("Error al cargar el archivo de propiedades. Se usaran valores por defecto", ex);
            System.err.println("Error al cargar el archivo de proiedades. Se usaran valores por defecto");
            setDefaults();

        }
    }

    public static synchronized Config getInstance() throws IOException{
        if (instance == null){
            instance = new Config();
        }
        return instance;
    }

    static synchronized void resertForTest(){
        instance = null;
    }

    static synchronized  void setResourceNameForTest(String newResourceName){
        resourceName = newResourceName == null || newResourceName.isBlank()?"config.properties" : newResourceName;
    }

    static synchronized void setFocerIOExceptionForTest(boolean value){
        focerIOExceptionForTest = value;
    }

    private void setDefaults(){
        properties.setProperty("database.url","jdbc:h2:mem:funko:DB_CLOSE_DEPLAY=-1");
        properties.setProperty("cache.size","5");
        properties.setProperty("database.init.tables","true");
    }

    public String getDatabaseUrl(){
        return properties.getProperty("database.url");
    }

    public int getCacheSize(){
        return Integer.parseInt(properties.getProperty("cache.size"));
    }

    public boolean isDataInitTables(){
        return Boolean.parseBoolean(properties.getProperty("database.init.tables"));
    }



}
