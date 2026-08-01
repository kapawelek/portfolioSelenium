import { test, expect } from '@playwright/test';
import { VetsPage } from '../pages/vets.page';
import { AppMainMenuBar } from '../pages/app-main-menu-bar.page';
import { ApiResetClient } from '../utils/api-reset-client';

test.describe.serial('Vets CRUD', () => {

  test.beforeAll(async () => {
    await ApiResetClient.resetDatabase();
  });

  test('Should add and edit a vet', async ({ page }) => {
    const vetsPage = new VetsPage(page);
    const appMainMenuBar = new AppMainMenuBar(page);

    await page.goto('https://kpaportfolio.netlify.app/app');
    await appMainMenuBar.openVetsAll();

    const randomLetters = String.fromCharCode(97 + Math.floor(Math.random() * 26)) + String.fromCharCode(97 + Math.floor(Math.random() * 26));
    const lastName = 'Dolittle' + randomLetters;
    const fullName = 'John ' + lastName;

    await vetsPage.clickAddVet();
    await vetsPage.fillVetForm('John', lastName);

    await expect(vetsPage.saveVetButton).toBeEnabled();
    await vetsPage.submitForm();

    await page.waitForURL('**/vets');
    let vetCell = await vetsPage.getVetRowByFullName(fullName);
    await expect(vetCell).toBeVisible();

    const newFirstName = 'Doctor';
    const newFullName = newFirstName + ' ' + lastName;

    await vetsPage.clickEditVet(fullName);

    await vetsPage.fillVetForm(newFirstName, lastName);
    await expect(vetsPage.saveVetButton).toBeEnabled();
    await vetsPage.submitForm();

    await page.waitForURL('**/vets');
    vetCell = await vetsPage.getVetRowByFullName(newFullName);
    await expect(vetCell).toBeVisible();
  });
});
