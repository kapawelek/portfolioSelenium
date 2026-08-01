import { test, expect } from '@playwright/test';
import { VetsPage } from '../pages/vets.page';
import { AppMainMenuBar } from '../pages/app-main-menu-bar.page';

test.describe('Vets Form Validation', () => {

  test('Should validate inputs and disable save button for invalid data', async ({ page }) => {
    const vetsPage = new VetsPage(page);
    const appMainMenuBar = new AppMainMenuBar(page);

    await page.goto('https://kpaportfolio.netlify.app/app');
    await appMainMenuBar.openVetsAll();

    await vetsPage.clickAddVet();
    await expect(vetsPage.saveVetButton).toBeDisabled();

    await vetsPage.enterFirstName('000');
    expect(await vetsPage.isFirstNameInvalid()).toBeTruthy();
    await expect(vetsPage.saveVetButton).toBeDisabled();

    await vetsPage.enterLastName('000');
    expect(await vetsPage.isLastNameInvalid()).toBeTruthy();
    await expect(vetsPage.saveVetButton).toBeDisabled();

    await vetsPage.enterFirstName('');
    expect(await vetsPage.isFirstNameInvalid()).toBeTruthy();
    await expect(vetsPage.saveVetButton).toBeDisabled();

    await vetsPage.enterLastName('');
    expect(await vetsPage.isLastNameInvalid()).toBeTruthy();
    await expect(vetsPage.saveVetButton).toBeDisabled();

    await vetsPage.fillVetForm('ValidDoctor', 'House');
    await expect(vetsPage.saveVetButton).toBeEnabled();
  });
});
