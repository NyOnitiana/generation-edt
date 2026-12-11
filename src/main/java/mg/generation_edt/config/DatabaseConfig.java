package mg.generation_edt.config;

import io.github.cdimascio.dotenv.Dotenv;

public class DatabaseConfig
{
    //Chargement du fichier .env
    private static final Dotenv dotenv = Dotenv.configure().ignoreIfMissing().load();
    //Recuperation d'une variable dans .env
    private static String getValue(String key)
    {
        String value = dotenv.get(key);

        if(value == null || value.isBlank())
        {
            throw new IllegalStateException("Variable " + key + " absente");
        }

        return value;
    }

    //Construction de l'URL pour le connecteur jdbc
    public static String getDatabaseUrl()
    {
        String host = getValue("DB_HOST");
        String port = getValue("DB_PORT");
        String database = getValue("DB_NAME");

        return "jdbc:mariadb://" + host + ":" + port + "/" + database + "?sslMode=disable&allowPublicKeyRetrieval=true";
    }

    //Recuperation des infprmations de l'utilisateurs mariadb
    public static String getUsername()
    {
        return getValue("DB_USER");
    }

    public static String getPassword()
    {
        return getValue("DB_PASSWORD");
    }
}
