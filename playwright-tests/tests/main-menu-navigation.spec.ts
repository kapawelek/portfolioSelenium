import { test, expect } from '@playwright/test';
import { AppMainMenuBar } from '../pages/app-main-menu-bar.page';

test.describe('Application navigation', () => {
  let appMainMenuBar: AppMainMenuBar;

  test.beforeEach(async ({ page }) => {
    await page.goto('https://kpaportfolio.netlify.app/app');
    appMainMenuBar = new AppMainMenuBar(page);
  });

  test('User can navigate through main app menu', async ({ page }) => {
    await appMainMenuBar.openHome();
    await expect(page).toHaveURL(/\/app$/);

    await appMainMenuBar.openOwnersSearch();
    await expect(page).toHaveURL(/\/owners$/);

    await appMainMenuBar.openOwnersAddNew();
    await expect(page).toHaveURL(/\/owners\/add$/);

    await appMainMenuBar.openVetsAll();
    await expect(page).toHaveURL(/\/vets$/);

    await appMainMenuBar.openVetsAddNew();
    await expect(page).toHaveURL(/\/vets\/add$/);

    await appMainMenuBar.openPetTypes();
    await expect(page).toHaveURL(/\/pettypes$/);

    await appMainMenuBar.openSpecialties();
    await expect(page).toHaveURL(/\/specialties$/);
  });
});
