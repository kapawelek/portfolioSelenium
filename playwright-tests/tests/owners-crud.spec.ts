import { test, expect } from '@playwright/test';
import { OwnersPage } from '../pages/owners.page';
import { AppMainMenuBar } from '../pages/app-main-menu-bar.page';
import { ApiResetClient } from '../utils/api-reset-client';

test.describe.serial('Owners CRUD', () => {

  test.beforeAll(async () => {
    await ApiResetClient.resetDatabase();
  });

  test('Should add a new owner successfully', async ({ page }) => {
    const ownersPage = new OwnersPage(page);
    const appMainMenuBar = new AppMainMenuBar(page);

    await page.goto('https://kpaportfolio.netlify.app/app');
    await appMainMenuBar.openOwnersAddNew();

    const randomLetters = String.fromCharCode(97 + Math.floor(Math.random() * 26)) + String.fromCharCode(97 + Math.floor(Math.random() * 26));
    const lastName = 'Test' + randomLetters;

    await ownersPage.fillOwnerForm('John', lastName, 'Street 1', 'Warsaw', '0123456789');

    await expect(ownersPage.submitButton).toBeEnabled({ timeout: 10000 });
    await ownersPage.submitForm();

    await page.waitForURL('**/owners');
    const ownerCell = await ownersPage.getOwnerRowByLastName(lastName);
    await expect(ownerCell).toBeVisible();
  });
});
