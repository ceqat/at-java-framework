import org.aeonbits.owner.Config;
import org.aeonbits.owner.Config.Sources;

@Sources({"classpath:${env}.properties",
        "classpath:dev.properties"})
public interface ProjectConfig extends Config {

    @Key("baseUrl")
    @DefaultValue("https://dzen.ru/?yredirect=true")
    String baseUrl();

    @Key("timeout")
    @DefaultValue("4000")
    long timeout();
}
