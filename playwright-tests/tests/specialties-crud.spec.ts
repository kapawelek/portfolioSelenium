import { test, expect } from '@playwright/test';
import { SpecialtiesPage } from '../pages/specialties.page';
import { AppMainMenuBar } from '../pages/app-main-menu-bar.page';
import { ApiResetClient } from '../utils/api-reset-client';

test.describe.serial('Specialties CRUD', () => {

  test.beforeAll(async () => {
    await ApiResetClient.resetDatabase();
  });

  test('Should add, edit and delete a specialty', async ({ page }) => {
    const specialtiesPage = new SpecialtiesPage(page);
    const appMainMenuBar = new AppMainMenuBar(page);

    await page.goto('https://kpaportfolio.netlify.app/app');
    await appMainMenuBar.openSpecialties();

    const randomLetters = String.fromCharCode(97 + Math.floor(Math.random() * 26)) + String.fromCharCode(97 + Math.floor(Math.random() * 26));
    const specialtyName = 'neurology' + randomLetters;

    await specialtiesPage.addSpecialty(specialtyName);
    await expect.poll(() => specialtiesPage.isSpecialtyPresent(specialtyName)).toBe(true);

    const newSpecialtyName = specialtyName + 'Edited';
    await specialtiesPage.editSpecialty(specialtyName, newSpecialtyName);
    await expect.poll(() => specialtiesPage.isSpecialtyPresent(newSpecialtyName)).toBe(true);

    await specialtiesPage.deleteSpecialty(newSpecialtyName);
    await expect.poll(() => specialtiesPage.isSpecialtyPresent(newSpecialtyName)).toBe(false);
  });
});
