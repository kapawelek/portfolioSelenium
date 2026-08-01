import { type Locator, type Page } from '@playwright/test';

export class PortfolioBar {
  readonly page: Page;
  readonly portfolioBarNav: Locator;

  constructor(page: Page) {
    this.page = page;
    this.portfolioBarNav = page.locator('nav').first();
  }

  async openAboutTab() {
    await this.portfolioBarNav.getByRole('link', { name: /informacje/i }).click();
  }

  async openApplicationTab() {
    await this.portfolioBarNav.getByRole('link', { name: /aplikacja/i }).click();
  }
  
  async openSeleniumTestsTab() {
    await this.portfolioBarNav.getByRole('link', { name: /testy selenium/i }).click();
  }

  async openApiTestsTab() {
    await this.portfolioBarNav.getByRole('link', { name: /testy api/i }).click();
  }

  async openIntegrationTestsTab() {
    await this.portfolioBarNav.getByRole('link', { name: /testy backendu/i }).click();
  }

  async isVisible(): Promise<boolean> {
    return await this.portfolioBarNav.isVisible();
  }
}
