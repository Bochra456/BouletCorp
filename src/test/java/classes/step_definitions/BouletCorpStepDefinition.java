package classes.step_definitions;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertTrue;
import classes.page_objects.BouletCorpPage;
import classes.utils.Setup;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class BouletCorpStepDefinition {
	private BouletCorpPage bouletCorpPage;
	
	 public BouletCorpStepDefinition() {
	    bouletCorpPage = new BouletCorpPage();
	    }

   @Given("j ouvre le lien de site BouletCorp")
   public void jouvreleLiendeSiteBouletCorp() {
	   bouletCorpPage.goToUrl();
	   
	   System.out.println("Open Browser");
   }
   @When("je clique sur le lien A propos")
   public void jecliquesurlelienApropos() {
	   bouletCorpPage.clickApropos();
	  
	  System.out.println("lien A propos est bien cliqué");
   }
   @Then("la page A propos est bien affichée")
   public void lapageAproposEstBienAffichee() {
	   assertTrue(Setup.getDriver().getCurrentUrl().contains("/about"));
	   
	   System.out.println("la page A propos est affichée");
   }
   
   @Then("le widget twitch est bien affiché")
   public void leWidgetTwitchEstBienAffiche() {
	   
	   
   }
   
   @Then("le widget mastodon est bien affiché")
   public void leWidgetMastodonEstBienAffiche() {
	   
	   
   }
   
   @Then("le widget instagram1 est bien affiché")
   public void leWidgetinstagram1EstBienAffiche() {
	  
	  
   }
   
   @Then("le widget instagram2 est bien affiché")
   public void leWidgetinstagram2EstBienAffiche() {

	    
   }
   
   @Then("le widget artstation est bien affiché")
   public void leWidgetArtstationEstBienAffiche() {
	   
	   
   }
   
   @Then("le widget lesnouillesrampantes est bien affiché")
   public void leWidgetLesnouillesrampantesEstBienAffiche() {
	   
	   
   }
   @Then("tous les widgets sont bien affichés")
   public void tousLesWidgetsSontBienAffiches() {

       assertAll("Vérification des widgets",
           () -> assertTrue(bouletCorpPage.twitchWidget.isDisplayed(), "Twitch widget non affiché"),
           () -> assertTrue(bouletCorpPage.mastodonWidget.isDisplayed(), "Mastodon widget non affiché"),
           () -> assertTrue(bouletCorpPage.instagram1Widget.isDisplayed(), "Instagram1 widget non affiché"),
           () -> assertTrue(bouletCorpPage.instagram2Widget.isDisplayed(), "Instagram2 widget non affiché"),
           () -> assertTrue(bouletCorpPage.artstationWidget.isDisplayed(), "ArtStation widget non affiché"),
           () -> assertTrue(bouletCorpPage.lesnouillesrampantesWidget.isDisplayed(), "Les Nouilles Rampantes widget non affiché"));

       System.out.println("Tous les widgets sont affichés");
   }
  
   }

