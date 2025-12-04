package api.lezione.__database.repositories;

import com.mysql.cj.jdbc.MysqlDataSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

@Configuration
public class DatabaseConfig {

    //PEr rendere un oggetto iniettabile si usa "@Bean"
    @Bean
    public DataSource dataSource() throws SQLException
    {
        MysqlDataSource ds = new MysqlDataSource();
        ds.setServerName("localhost");
        ds.setPort(3306);
        ds.setUser("Mattia");
        ds.setPassword("root1999!");
        ds.setDatabaseName("lezione_api_1");
        ds.setUseSSL(false);
        ds.setAllowPublicKeyRetrieval(true);

        return ds;
    }
    @Bean
    public Connection connection(DataSource dataSource) throws SQLException
    {
        return dataSource.getConnection();
    }
}
