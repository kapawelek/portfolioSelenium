import { type Locator, type Page, expect } from '@playwright/test';

export class PetTypesPage {
  readonly page: Page;
  readonly table: Locator;
  readonly addButton: Locator;
  readonly nameInput: Locator;
  readonly saveButton: Locator;
  readonly updateButton: Locator;

  constructor(page: Page) {
    this.page = page;

    this.table = page.locator('#pettypes');
    this.addButton = page.getByRole('button', { name: 'Add', exact: true });
    this.nameInput = page.locator('#name');
    this.saveButton = page.getByRole('button', { name: 'Save', exact: true });
    this.updateButton = page.getByRole('button', { name: 'Update', exact: true });
  }

  private getInputs(): Promise<Locator[]> {
    return this.table.locator('input[name="pettype_name"]').all();
  }

  private async findRowByName(name: string): Promise<Locator | null> {
    for (const input of await this.getInputs()) {
      if ((await input.inputValue()).toLowerCase() === name.toLowerCase()) {
        return input.locator('xpath=ancestor::tr');
      }
    }
    return null;
  }

  async addPetType(name: string) {
    await this.addButton.click();
    await this.nameInput.fill(name);
    await this.saveButton.click();
  }

  async editPetType(oldName: string, newName: string) {
    const row = await this.findRowByName(oldName);
    await row!.getByRole('button', { name: 'Edit', exact: true }).click();
    await expect(this.nameInput).toHaveValue(oldName);
    await this.nameInput.fill(newName);
    await this.updateButton.click();
  }

  async deletePetType(name: string) {
    const row = await this.findRowByName(name);
    await row!.getByRole('button', { name: 'Delete', exact: true }).click();
  }

  async isPetTypePresent(name: string): Promise<boolean> {
    return (await this.findRowByName(name)) !== null;
  }
}
