import { test, expect } from '@playwright/test';
import { OwnersPage } from '../pages/owners.page';
import { AppMainMenuBar } from '../pages/app-main-menu-bar.page';

test.describe('Owners Form Validation', () => {

  test('Should validate inputs and disable submit button for invalid data', async ({ page }) => {
    const ownersPage = new OwnersPage(page);
    const appMainMenuBar = new AppMainMenuBar(page);

    await page.goto('https://kpaportfolio.netlify.app/app');
    await appMainMenuBar.openOwnersAddNew();

    await expect(ownersPage.submitButton).toBeDisabled();

    await ownersPage.enterFirstName('12345');
    expect(await ownersPage.isFirstNameInvalid()).toBeTruthy();
    await expect(ownersPage.submitButton).toBeDisabled();

    await ownersPage.enterFirstName('');
    expect(await ownersPage.isFirstNameInvalid()).toBeTruthy();
    await expect(ownersPage.submitButton).toBeDisabled();

    await ownersPage.enterLastName('12345');
    expect(await ownersPage.isLastNameInvalid()).toBeTruthy();
    await expect(ownersPage.submitButton).toBeDisabled();

    await ownersPage.enterLastName('');
    expect(await ownersPage.isLastNameInvalid()).toBeTruthy();
    await expect(ownersPage.submitButton).toBeDisabled();

    await ownersPage.enterTelephone('NotANumber');
    expect(await ownersPage.isTelephoneInvalid()).toBeTruthy();
    await expect(ownersPage.submitButton).toBeDisabled();

    await ownersPage.enterTelephone('');
    expect(await ownersPage.isTelephoneInvalid()).toBeTruthy();
    await expect(ownersPage.submitButton).toBeDisabled();

    await ownersPage.enterAddress('ValidAddress');
    expect(await ownersPage.isAddressInvalid()).toBeFalsy();
    await expect(ownersPage.submitButton).toBeDisabled();

    await ownersPage.enterAddress('');
    expect(await ownersPage.isAddressInvalid()).toBeTruthy();
    await expect(ownersPage.submitButton).toBeDisabled();

    await ownersPage.enterCity('ValidCity');
    expect(await ownersPage.isCityInvalid()).toBeFalsy();
    await expect(ownersPage.submitButton).toBeDisabled();

    await ownersPage.enterCity('');
    expect(await ownersPage.isCityInvalid()).toBeTruthy();
    await expect(ownersPage.submitButton).toBeDisabled();

    await ownersPage.fillOwnerForm('ValidName', 'ValidLast', 'ValidAddress', 'ValidCity', '1234567890');
    await expect(ownersPage.submitButton).toBeEnabled();
  });
});
