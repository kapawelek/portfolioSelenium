import { test, expect } from '@playwright/test';
import { PetTypesPage } from '../pages/pet-types.page';
import { AppMainMenuBar } from '../pages/app-main-menu-bar.page';
import { ApiResetClient } from '../utils/api-reset-client';

test.describe.serial('Pet Types CRUD', () => {

  test.beforeAll(async () => {
    await ApiResetClient.resetDatabase();
  });

  test('Should add, edit and delete a pet type', async ({ page }) => {
    const petTypesPage = new PetTypesPage(page);
    const appMainMenuBar = new AppMainMenuBar(page);

    await page.goto('https://kpaportfolio.netlify.app/app');
    await appMainMenuBar.openPetTypes();

    const randomLetters = String.fromCharCode(97 + Math.floor(Math.random() * 26)) + String.fromCharCode(97 + Math.floor(Math.random() * 26));
    const typeName = 'Dino' + randomLetters;

    await petTypesPage.addPetType(typeName);
    await expect.poll(() => petTypesPage.isPetTypePresent(typeName)).toBe(true);

    const newTypeName = typeName + 'Rex';
    await petTypesPage.editPetType(typeName, newTypeName);
    await expect.poll(() => petTypesPage.isPetTypePresent(newTypeName)).toBe(true);

    await petTypesPage.deletePetType(newTypeName);
    await expect.poll(() => petTypesPage.isPetTypePresent(newTypeName)).toBe(false);
  });
});
