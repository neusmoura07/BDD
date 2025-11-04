package main.java.cucumber.steps;

import main.java.cucumber.*;
import io.cucumber.java.en.Given;

public class TransferSteps {

    private final FrequentFlyerHelper frequentFlyerHelper;

    public TransferSteps(FrequentFlyerHelper helper) {
        this.frequentFlyerHelper = helper;
    }

    @Given("^(.+) is a Frequent Flyer member$")
    public void a_Frequent_Flyer_member(String name) {
        FrequentFlyer member = FrequentFlyer.called(name);
        frequentFlyerHelper.setFrequentFlyer(member);
    }
}
