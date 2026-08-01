import { test, expect } from '@playwright/test';
import { OwnersPage } from '../pages/owners.page';
import { AppMainMenuBar } from '../pages/app-main-menu-bar.page';
import { ApiResetClient } from '../utils/api-reset-client';

test.describe.serial('Owners Search', () => {

  test.beforeAll(async () => {
    await ApiResetClient.resetDatabase();
  });

  test('Should find an existing owner', async ({ page }) => {
    const ownersPage = new OwnersPage(page);
    const appMainMenuBar = new AppMainMenuBar(page);

    await page.goto('https://kpaportfolio.netlify.app/app');
    await appMainMenuBar.openOwnersAddNew();

    const randomLetters = String.fromCharCode(97 + Math.floor(Math.random() * 26)) + String.fromCharCode(97 + Math.floor(Math.random() * 26));
    const uniqueLastName = 'Search' + randomLetters;

    await ownersPage.fillOwnerForm('John', uniqueLastName, 'Street 1', 'Warsaw', '0123456789');
    await expect(ownersPage.submitButton).toBeEnabled();
    await ownersPage.submitForm();
    await page.waitForURL('**/owners');

    await page.goto('https://kpaportfolio.netlify.app/app');
    await appMainMenuBar.openOwnersSearch();

    await ownersPage.searchOwner(uniqueLastName);

    const ownerCell = await ownersPage.getOwnerRowByLastName(uniqueLastName);
    await expect(ownerCell).toBeVisible();
  });

  test('Should not find a non-existing owner', async ({ page }) => {
    const ownersPage = new OwnersPage(page);
    const appMainMenuBar = new AppMainMenuBar(page);

    await page.goto('https://kpaportfolio.netlify.app/app');
    await appMainMenuBar.openOwnersSearch();

    const fakeName = 'NonExistingUserXYZ';
    await ownersPage.searchOwner(fakeName);

    const ownerCell = await ownersPage.getOwnerRowByLastName(fakeName);
    await expect(ownerCell).toBeHidden();
  });
});
