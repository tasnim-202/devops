import { TestBed } from '@angular/core/testing';
import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { EntrepriseService } from './entreprise.service';
import { EquipeService } from './equipe.service';
import { ProjetService } from './projet.service';
import { ProjetDetailleService } from './projet-detaille.service';

describe('Services HTTP', () => {
  let http: HttpTestingController;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    http = TestBed.inject(HttpTestingController);
  });

  afterEach(() => http.verify());

  function expectCall(method: string, url: string) {
    const req = http.expectOne(url);
    expect(req.request.method).toBe(method);
    req.flush({});
  }

  it('EntrepriseService appelle les bons endpoints', () => {
    const s = TestBed.inject(EntrepriseService);
    const api = 'http://localhost:8080/entreprise';
    s.getAll().subscribe();      expectCall('GET', `${api}/all`);
    s.getById(1).subscribe();    expectCall('GET', `${api}/get/1`);
    s.add({ nom: 'A', adresse: 'B' }).subscribe();    expectCall('POST', `${api}/add`);
    s.update({ id: 1, nom: 'A', adresse: 'B' }).subscribe(); expectCall('PUT', `${api}/update`);
    s.delete(1).subscribe();     expectCall('DELETE', `${api}/delete/1`);
  });

  it('EquipeService appelle les bons endpoints', () => {
    const s = TestBed.inject(EquipeService);
    const api = 'http://localhost:8080/equipe';
    s.getAll().subscribe();      expectCall('GET', `${api}/all`);
    s.getById(2).subscribe();    expectCall('GET', `${api}/get/2`);
    s.add({ nom: 'E', specialite: 'Java' }).subscribe();    expectCall('POST', `${api}/add`);
    s.update({ id: 2, nom: 'E', specialite: 'Java' }).subscribe(); expectCall('PUT', `${api}/update`);
    s.delete(2).subscribe();     expectCall('DELETE', `${api}/delete/2`);
    s.assignToEntreprise(2, 5).subscribe(); expectCall('PUT', `${api}/assign-entreprise/2/5`);
  });

  it('ProjetService appelle les bons endpoints', () => {
    const s = TestBed.inject(ProjetService);
    const api = 'http://localhost:8080/projet';
    s.getAll().subscribe();      expectCall('GET', `${api}/all`);
    s.getById(3).subscribe();    expectCall('GET', `${api}/get/3`);
    s.add({ sujet: 'S' }).subscribe();           expectCall('POST', `${api}/add`);
    s.update({ id: 3, sujet: 'S' }).subscribe(); expectCall('PUT', `${api}/update`);
    s.delete(3).subscribe();     expectCall('DELETE', `${api}/delete/3`);
  });

  it('ProjetDetailleService appelle les bons endpoints', () => {
    const s = TestBed.inject(ProjetDetailleService);
    const api = 'http://localhost:8080/projet-detaille';
    const pd = { description: 'D', technologie: 'T', coutProvisoire: 10, dateDebut: '2026-12-01' };
    s.getAll().subscribe();      expectCall('GET', `${api}/all`);
    s.getById(4).subscribe();    expectCall('GET', `${api}/get/4`);
    s.add(pd).subscribe();       expectCall('POST', `${api}/add`);
    s.update({ id: 4, ...pd }).subscribe(); expectCall('PUT', `${api}/update`);
    s.delete(4).subscribe();     expectCall('DELETE', `${api}/delete/4`);
    s.assignToProjet(4, 3).subscribe(); expectCall('PUT', `${api}/assign-projet/4/3`);
  });
});
