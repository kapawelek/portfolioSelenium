import { type Locator, type Page } from '@playwright/test';

export class OwnersPage {
  readonly page: Page;
  readonly firstNameInput: Locator;
  readonly lastNameInput: Locator;
  readonly addressInput: Locator;
  readonly cityInput: Locator;
  readonly telephoneInput: Locator;
  readonly submitButton: Locator;
  readonly searchInput: Locator;
  readonly findOwnersButton: Locator;

  constructor(page: Page) {
    this.page = page;

    this.firstNameInput = page.locator('#firstName');
    this.lastNameInput = page.locator('#lastName');
    this.addressInput = page.locator('#address');
    this.cityInput = page.locator('#city');
    this.telephoneInput = page.locator('#telephone');
    
    this.submitButton = page.locator('button[type="submit"]').filter({ hasText: 'Add Owner' }).first();

    this.searchInput = page.locator('input[type="search"]').or(page.locator('input[name="lastName"]'));
    this.findOwnersButton = page.locator('button').filter({ hasText: 'Find Owner' });
  }

  async fillOwnerForm(firstName: string, lastName: string, address: string, city: string, telephone: string) {
    await this.firstNameInput.fill(firstName);
    await this.lastNameInput.fill(lastName);
    await this.addressInput.fill(address);
    await this.cityInput.fill(city);
    await this.telephoneInput.fill(telephone);
  }

  async submitForm() {
    await this.submitButton.click();
  }

  async searchOwner(query: string) {
    await this.searchInput.fill(query);
    await this.findOwnersButton.click();
  }

  async getOwnerRowByLastName(lastName: string): Promise<Locator> {
    return this.page.getByRole('cell', { name: new RegExp(lastName, 'i') }).first();
  }

  async enterFirstName(text: string) {
    await this.firstNameInput.fill(text);
    await this.page.getByRole('heading').first().click();
  }

  async enterLastName(text: string) {
    await this.lastNameInput.fill(text);
    await this.page.getByRole('heading').first().click();
  }

  async enterAddress(text: string) {
    await this.addressInput.fill(text);
    await this.page.getByRole('heading').first().click();
  }

  async enterCity(text: string) {
    await this.cityInput.fill(text);
    await this.page.getByRole('heading').first().click();
  }

  async enterTelephone(text: string) {
    await this.telephoneInput.fill(text);
    await this.page.getByRole('heading').first().click();
  }

  async isFirstNameInvalid(): Promise<boolean> {
    const className = await this.firstNameInput.getAttribute('class');
    return className ? className.includes('ng-invalid') : false;
  }

  async isLastNameInvalid(): Promise<boolean> {
    const className = await this.lastNameInput.getAttribute('class');
    return className ? className.includes('ng-invalid') : false;
  }

  async isAddressInvalid(): Promise<boolean> {
    const className = await this.addressInput.getAttribute('class');
    return className ? className.includes('ng-invalid') : false;
  }

  async isCityInvalid(): Promise<boolean> {
    const className = await this.cityInput.getAttribute('class');
    return className ? className.includes('ng-invalid') : false;
  }

  async isTelephoneInvalid(): Promise<boolean> {
    const className = await this.telephoneInput.getAttribute('class');
    return className ? className.includes('ng-invalid') : false;
  }
}
