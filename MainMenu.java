public class MainMenu {
   
    MainMenu(){
       
    }

    public void NewGame(){
        String chosenPet = ChoosePet();
        Pet pet;
        if (chosenPet == "Delivery Truck"){
            pet = new Pet(100, 100, 100, 100, "Normal", 0, "Delivery Truck");

        }
        else if (chosenPet == "Tow Truck"){
            pet = new Pet(100, 100, 100, 100, "Normal", 0, "Tow Truck");
        }
        else if (chosenPet == "Monster Truck"){
            pet = new Pet(100, 100, 100, 100, "Normal", 0, "Monster Truck");
        }
        /*
         * Ask the user to choose the name of the pet
         */
        String petName = input();
        pet.setName(petName);
    }

    public void LoadGame(){

    }

    public String ChoosePet(){
        /*
         * UI to have the user choose between the three types of pets
         */
        return pet_choice;

    }

    public void enterTutorial(){

    }

    public void enterSettings(){

    }

    public void enterParentalControls(){

    }
    

}