package SeleniumClass.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
    public WebDriver driver;

    //Buscando o botão para entrar na página de cadastrar um pet
    @FindBy(id = "open-register-page")
    public WebElement botaoRegisterPetPage;

    //Buscando o botão para apresentar a promoção
    @FindBy(id = "promotion-button")
    public WebElement botaoPromotion;

    //Buscando o botão de logOff
    @FindBy(id = "logout-button")
    public WebElement botaoLogOff;

    //Buscando o botão de login no topo da página
    @FindBy(id = "nav-login")
    public WebElement botaoLogIn;

    public HomePage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    
    //Botão para entrar na tela para cadastro de Pet
    public void botaoCadastroPet(){
        botaoRegisterPetPage.click();//Clicar no botão para ir para a página de cadastro de pet
    }

    //Botão para fazer o LogOff
    public void realizarLogoff(){
        botaoLogOff.click();//Clicar no botão de logoff (Sair)
    }

    //Botão para ver a promoção
    public void botaoPromotion(){
        botaoPromotion.click();//Clicar no botão da promoção
    }

    //Botão para clicar no "Login" do menu superior
    public void botaoLogin(){
        botaoLogIn.click();//Clicar no botão de Login no topo da tela
    }
}
