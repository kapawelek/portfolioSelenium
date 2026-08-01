import { test, expect } from '@playwright/test';
import { AppMainMenuBar } from '../pages/app-main-menu-bar.page';
import { PortfolioBar } from '../pages/portfolio-bar.page';

test.describe('Portfolio page navigation', () => {
  let portfolioBar: PortfolioBar;
  let appMainMenuBar: AppMainMenuBar;

  test.beforeEach(async ({ page }) => {
    await page.goto('https://kpaportfolio.netlify.app/');
    portfolioBar = new PortfolioBar(page);
    appMainMenuBar = new AppMainMenuBar(page);
  });

  test('Portfolio bar and main menu are visible on Application tab', async () => {
    await portfolioBar.openApplicationTab();

    await expect(portfolioBar.portfolioBarNav).toBeVisible();
    await expect(appMainMenuBar.mainMenuNav).toBeVisible();

    await portfolioBar.openAboutTab();

    await expect(portfolioBar.portfolioBarNav).toBeVisible();
    await expect(appMainMenuBar.mainMenuNav).toBeHidden();
  });
});
