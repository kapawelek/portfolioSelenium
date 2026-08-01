import { type Locator, type Page } from '@playwright/test';

export class VetsPage {
  readonly page: Page;
  readonly addVetButton: Locator;
  readonly saveVetButton: Locator;
  readonly firstNameInput: Locator;
  readonly lastNameInput: Locator;

  constructor(page: Page) {
    this.page = page;

    this.addVetButton = page.locator('button, a').filter({ hasText: 'Add Vet' }).first();
    this.saveVetButton = page.locator('button, a').filter({ hasText: 'Save Vet' }).first();

    this.firstNameInput = page.locator('#firstName');
    this.lastNameInput = page.locator('#lastName');
  }

  async clickAddVet() {
    await this.addVetButton.click();
  }

  async fillVetForm(firstName: string, lastName: string) {
    await this.firstNameInput.fill(firstName);
    await this.lastNameInput.fill(lastName);
  }

  async submitForm() {
    await this.saveVetButton.click();
  }

  async getVetRowByFullName(fullName: string): Promise<Locator> {
    return this.page.getByRole('cell', { name: new RegExp(fullName, 'i') }).first();
  }

  async clickEditVet(fullName: string) {
    const row = this.page.locator('tr').filter({ has: this.page.getByRole('cell', { name: new RegExp(fullName, 'i') }) });
    await row.locator('button').filter({ hasText: 'Edit Vet' }).click();
  }

  async enterFirstName(text: string) {
    await this.firstNameInput.fill(text);
    await this.page.getByRole('heading').first().click();
  }

  async enterLastName(text: string) {
    await this.lastNameInput.fill(text);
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
}
