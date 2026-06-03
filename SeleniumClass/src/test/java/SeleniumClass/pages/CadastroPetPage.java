package SeleniumClass.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class CadastroPetPage {
    
    public WebDriver driver;

    //Buscando o campo de nome do pet
    @FindBy(id = "pet-name")
    public WebElement campoPetName;

    //Buscando o campo do nome do dono
    @FindBy(id = "pet-owner")
    public WebElement campoPetOwner;

    //Buscando o campo de seleção da espécie
    @FindBy(id = "pet-species")
    public WebElement selectSpecies;

    //Buscando o campo de idade do pet
    @FindBy(id = "pet-age")
    public WebElement campoPetAge;

    //Buscando o campo de observações clínicas do pet
    @FindBy(id = "pet-notes")
    public WebElement campoPetNotes;

    //Buscando o checkbox de vacinação em dia do pet
    @FindBy(id = "pet-vaccinated")
    public WebElement campoVacinacao;

    //Buscando o campo de Upload de arquivo
    @FindBy(id = "pet-photo")
    public WebElement campoUploadFotoPet;

    //Buscando o botão salvar cadastro de pet
    @FindBy(id = "save-pet-button")
    public WebElement botaoSavePet;

    public CadastroPetPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    //Informações que são enviadas para os campos para cadastro de pet
    public void cadastroPet(String nomePet, String petOwner, String species, String age, String notes){
        campoPetName.sendKeys(nomePet);//O que será preenchido no nome do Pet
        campoPetOwner.sendKeys(petOwner);//O que será preenchido no nome dono do pet
        Select selectOpcao = new Select(selectSpecies);//campo de seleção da espécie
        selectOpcao.selectByValue(species);//qual espécie selecionar
        campoPetAge.sendKeys(age);//O que será preenchido na idade do Pet
        campoPetNotes.sendKeys(notes);//O que será preenchido na nota
        campoVacinacao.click();//Clicar no checkbox de vacinação
        botaoSavePet.click();//Botão salvar cadastro de pet
    }

    //Fazer o input da foto no campo
    public void uploadFotoPet(String locationArquivo){
        campoUploadFotoPet.sendKeys(locationArquivo);//Localização da foto que vai ser inserida no campo
    }

    //Retorna o que está no campo de upload da foto para ver se está vazio ou não
    public String campoUpload(){
        //Pega o valor que está no campo de upload
        String textoCampo = campoUploadFotoPet.getAttribute("value");
        return textoCampo;//retorna o valor como string
    }
}
