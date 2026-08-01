import { request } from '@playwright/test';

export class ApiResetClient {
  static async resetDatabase(backendUrl: string = 'https://portfoliobackend-a0n7.onrender.com/petclinic/api') {
    console.log(`Resetting database via API at ${backendUrl}...`);

    const apiContext = await request.newContext();

    let retries = 3;
    let response;

    while (retries > 0) {
      try {
        response = await apiContext.post(`${backendUrl}/resetdb`, {
          timeout: 15000, 
        });

        if (response.ok()) {
          console.log('Database reset complete.');
          await apiContext.dispose();
          return;
        }

        console.log(`DB reset returned HTTP ${response.status()}, retrying... (${retries} attempts left)`);
      } catch (error: any) {
        console.log(`DB reset failed with exception: ${error.message}, retrying... (${retries} attempts left)`);
      }
      
      retries--;
      await new Promise(resolve => setTimeout(resolve, 2000));
    }
    
    await apiContext.dispose();
    throw new Error(`DB reset failed permanently after retries. Last status: ${response?.status()}`);
  }
}
