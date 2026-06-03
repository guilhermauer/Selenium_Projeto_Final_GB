package SeleniumClass.pages;

import java.time.Duration;

import org.junit.After;
import org.junit.Before;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class baseTest {
    private final String URL = "file:///C:/Users/gberilo/Downloads/desafio_final_selenium_java.html";
    protected WebDriver driver;

    //Antes de iniciar cada teste ele abre o chrome e a url
    @Before
    public final void iniciar(){
        driver = new ChromeDriver();
        driver.get(URL);
        //Espera de no máximo 3 segundos para encontrar algo necessário na tela antes de dar erro
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
    }

    //Após cada teste é esperado 3segundos e fecha o navegador
    @After
    public void fechar() throws InterruptedException{
        Thread.sleep(3000);
        driver.quit();
    }
}
