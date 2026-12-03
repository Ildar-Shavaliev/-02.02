package org.example;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.Random;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class FortuneCookieFactoryTest {
    private static FortuneCookieFactory factory;

    @BeforeEach
    public void beforeEach() {
        FortuneConfig config = new FortuneConfig(true);
        ArrayList<String> positive = new ArrayList<>();
        positive.add("positive");
        ArrayList<String> negative = new ArrayList<>();
        negative.add("negative");
        factory = new FortuneCookieFactory(
                config,
                positive,
                negative
        );
    }

    @Test
    public void shouldIncrementCountByOneAfterOneCookieBaked() {
        factory.bakeFortuneCookie();
        assertEquals(1, factory.getCookiesBaked());
    }

    @Test
    public void shouldIncrementCountByTwoAfterTwoCookiesBaked() {
        factory.bakeFortuneCookie();
        factory.bakeFortuneCookie();
        assertEquals(2, factory.getCookiesBaked());
    }

    @Test
    public void shouldSetCounterToZeroAfterResetCookieCreatedCall() {
        factory.bakeFortuneCookie();
        assertEquals(1, factory.getCookiesBaked());
        factory.resetCookiesCreated();
        assertEquals(0, factory.getCookiesBaked());
    }
}

class FortuneCookieFactory {
    private final FortuneConfig fortuneConfig;
    private int cookiesBaked = 0;

    private final Random rnd = new Random();
    private final ArrayList<String> goodFortune;
    private final ArrayList<String> badFortune;

    public FortuneCookieFactory(FortuneConfig fortuneConfig, ArrayList<String> goodFortune, ArrayList<String> badFortune) {
        this.fortuneConfig = fortuneConfig;
        this.goodFortune = goodFortune;
        this.badFortune = badFortune;
    }

    /**
     * Возвращает количество испечённых печенек
     */
    public int getCookiesBaked() {
        return this.cookiesBaked;
    }

    /**
     * Обнуляет счётчик созданных печенек
     */
    public void resetCookiesCreated() {
        this.cookiesBaked = 0;
    }

    /**
     * Печёт печеньку!
     */
    public FortuneCookie bakeFortuneCookie() {
        final String fortune;

        // Возвращает хорошее или плохое предсказание
        if (this.fortuneConfig.isPositive()) {
            fortune = goodFortune.get(rnd.nextInt(goodFortune.size()));
        } else {
            fortune = badFortune.get(rnd.nextInt(badFortune.size()));
        }
        incrementNumberOfCookiesCreated();
        return new FortuneCookie(fortune);
    }

    /**
     * Увеличивает счётчик испечённых печенек
     */
    private void incrementNumberOfCookiesCreated() {
        this.cookiesBaked++;
    }
}

class FortuneCookieControllerTest {

    private static FortuneCookieController goodFactoryController;
    private static FortuneCookieController badFactoryController;

    public static FortuneCookieFactory create(boolean isPositive) {
        FortuneConfig config = new FortuneConfig(isPositive);
        ArrayList<String> positive = new ArrayList<>();
        positive.add("positive");
        ArrayList<String> negative = new ArrayList<>();
        negative.add("negative");
        return new FortuneCookieFactory(config,
                positive,
                negative
        );
    }

    @BeforeAll
    public static void beforeAll() {
        goodFactoryController = new FortuneCookieController(create(true));
        badFactoryController = new FortuneCookieController(create(false));
    }

    @Test
    public void shouldReturnPositiveFortune() {
        FortuneCookie cookie = goodFactoryController.tellFortune();
        assertEquals("positive", cookie.getFortuneText());
    }

    @Test
    public void shouldReturnNegativeFortune() {
        FortuneCookie cookie = badFactoryController.tellFortune();
        assertEquals("negative", cookie.getFortuneText());
    }
}

class FortuneConfig {
    private final boolean isPositive;

    public FortuneConfig(boolean isPositive) {
        this.isPositive = isPositive;
    }

    public boolean isPositive() {
        return isPositive;
    }
}

class FortuneCookie {
    private final String fortuneText;

    public FortuneCookie(String fortuneText) {
        this.fortuneText = fortuneText;
    }

    public String getFortuneText() {
        return this.fortuneText;
    }
}
class FortuneCookieController {

    private final FortuneCookieFactory fortuneCookieFactory;

    public FortuneCookieController (FortuneCookieFactory fortuneCookieFactory) {
        this.fortuneCookieFactory = fortuneCookieFactory;
    }

    public FortuneCookie tellFortune() {
        return this.fortuneCookieFactory.bakeFortuneCookie();
    }
}