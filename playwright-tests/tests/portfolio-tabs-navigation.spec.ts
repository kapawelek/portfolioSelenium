import { test, expect } from '@playwright/test';
import { PortfolioBar } from '../pages/portfolio-bar.page';

test.describe('Top portfolio tabs', () => {
  let portfolioBar: PortfolioBar;

  test.beforeEach(async ({ page }) => {
    await page.goto('https://kpaportfolio.netlify.app/');
    portfolioBar = new PortfolioBar(page);
  });

  test('User can navigate between Portfolio tabs', async ({ page }) => {
    await portfolioBar.openApplicationTab();
    await expect(page).toHaveURL(/\/app$/);

    await portfolioBar.openAboutTab();
    await expect(page).toHaveURL(/\/about$/);

    await portfolioBar.openSeleniumTestsTab();
    await expect(page).toHaveURL(/\/selenium$/);

    await portfolioBar.openIntegrationTestsTab();
    await expect(page).toHaveURL(/\/integration$/);

    await portfolioBar.openApiTestsTab();
    await expect(page).toHaveURL(/\/api$/);
  });
});
