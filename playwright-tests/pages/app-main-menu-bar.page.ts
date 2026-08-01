import { type Locator, type Page } from '@playwright/test';

export class AppMainMenuBar {
  readonly page: Page;
  readonly mainMenuNav: Locator;

  constructor(page: Page) {
    this.page = page;
    this.mainMenuNav = page.locator('nav.navbar.navbar-default');
  }

  private getTopMenuItem(label: string, isDropdown: boolean = false) {
    const role = isDropdown ? 'button' : 'link';
    return this.mainMenuNav.getByRole(role, { name: new RegExp(label, 'i'), exact: true });
  }

  private getDropDownItem(parentLabel: string, itemLabel: string) {
    return this.mainMenuNav
      .locator('li.dropdown')
      .filter({ has: this.page.getByRole('button', { name: new RegExp(parentLabel, 'i') }) })
      .getByRole('link', { name: new RegExp(itemLabel, 'i') });
  }

  async openHome() {
    await this.getTopMenuItem('Home', false).click();
  }

  async openOwnersSearch() {
    await this.getTopMenuItem('Owners', true).click();
    await this.getDropDownItem('Owners', 'Search').click();
  }

  async openOwnersAddNew() {
    await this.getTopMenuItem('Owners', true).click();
    await this.getDropDownItem('Owners', 'Add New').click();
  }

  async openVetsAll() {
    await this.getTopMenuItem('Veterinarians', true).click();
    await this.getDropDownItem('Veterinarians', 'All').click();
  }

  async openVetsAddNew() {
    await this.getTopMenuItem('Veterinarians', true).click();
    await this.getDropDownItem('Veterinarians', 'Add New').click();
  }

  async openPetTypes() {
    await this.getTopMenuItem('Pet Types', false).click();
  }

  async openSpecialties() {
    await this.getTopMenuItem('Specialties', false).click();
  }

  async isMainMenuVisible(): Promise<boolean> {
    return await this.mainMenuNav.isVisible();
  }
}
