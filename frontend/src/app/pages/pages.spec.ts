import { TestBed } from '@angular/core/testing';
import { of } from 'rxjs';
import { vi } from 'vitest';
import { EntreprisesComponent } from './entreprises/entreprises';
import { EquipesComponent } from './equipes/equipes';
import { ProjetsComponent } from './projets/projets';
import { ProjetsDetaillesComponent } from './projets-detailles/projets-detailles';
import { EntrepriseService } from '../services/entreprise.service';
import { EquipeService } from '../services/equipe.service';
import { ProjetService } from '../services/projet.service';
import { ProjetDetailleService } from '../services/projet-detaille.service';

/** Faux service CRUD : chaque methode renvoie un Observable immediat. */
function mockCrud<T>(liste: T[]) {
  return {
    getAll: vi.fn(() => of(liste)),
    add: vi.fn(() => of({})),
    update: vi.fn(() => of({})),
    delete: vi.fn(() => of(undefined)),
  };
}

const entreprises = [{ id: 1, nom: 'Esprit', adresse: 'Tunis' }];
const equipes = [{ id: 1, nom: 'Equipe A', specialite: 'Java', entreprise: { id: 1, nom: 'Esprit' } }];
const projets = [{ id: 1, sujet: 'DevOps' }];
const details = [{ id: 1, description: 'CI', technologie: 'Jenkins', coutProvisoire: 100, dateDebut: '2026-12-01', projet: { id: 1 } }];

describe('Pages CRUD', () => {
  let entrepriseSrv: ReturnType<typeof mockCrud>;
  let equipeSrv: ReturnType<typeof mockCrud>;
  let projetSrv: ReturnType<typeof mockCrud>;
  let detailSrv: ReturnType<typeof mockCrud>;

  beforeEach(async () => {
    entrepriseSrv = mockCrud(entreprises);
    equipeSrv = mockCrud(equipes);
    projetSrv = mockCrud(projets);
    detailSrv = mockCrud(details);
    await TestBed.configureTestingModule({
      providers: [
        { provide: EntrepriseService, useValue: entrepriseSrv },
        { provide: EquipeService, useValue: equipeSrv },
        { provide: ProjetService, useValue: projetSrv },
        { provide: ProjetDetailleService, useValue: detailSrv },
      ],
    }).compileComponents();
  });

  afterEach(() => vi.restoreAllMocks());

  it('EntreprisesComponent : chargement, ajout, modification, suppression', async () => {
    const fixture = TestBed.createComponent(EntreprisesComponent);
    const c = fixture.componentInstance;
    fixture.detectChanges();
    await fixture.whenStable();
    expect(c.entreprises()).toEqual(entreprises);
    expect(fixture.nativeElement.textContent).toContain('Esprit');

    c.openAdd();
    c.update('nom', 'Nouvelle');
    fixture.detectChanges();
    c.save();
    expect(entrepriseSrv.add).toHaveBeenCalledWith({ nom: 'Nouvelle', adresse: '' });
    expect(c.showForm()).toBe(false);

    c.edit(entreprises[0]);
    expect(c.editMode()).toBe(true);
    c.save();
    expect(entrepriseSrv.update).toHaveBeenCalled();

    vi.spyOn(window, 'confirm').mockReturnValue(false);
    c.delete(1);
    expect(entrepriseSrv.delete).not.toHaveBeenCalled();
    vi.spyOn(window, 'confirm').mockReturnValue(true);
    c.delete(1);
    expect(entrepriseSrv.delete).toHaveBeenCalledWith(1);
  });

  it('EquipesComponent : chargement, ajout avec et sans entreprise, suppression', async () => {
    const fixture = TestBed.createComponent(EquipesComponent);
    const c = fixture.componentInstance;
    fixture.detectChanges();
    await fixture.whenStable();
    expect(c.equipes()).toEqual(equipes);
    expect(c.entreprises()).toEqual(entreprises);

    c.openAdd();
    c.update('nom', 'Equipe B');
    fixture.detectChanges();
    c.save();
    expect(equipeSrv.add).toHaveBeenCalledWith({ nom: 'Equipe B', specialite: '', entreprise: undefined });

    c.edit(equipes[0]);
    expect(c.selectedEntrepriseId()).toBe(1);
    c.save();
    expect(equipeSrv.update).toHaveBeenCalledWith(expect.objectContaining({ entreprise: { id: 1 } }));

    c.edit({ nom: 'Sans', specialite: 'X' });
    expect(c.selectedEntrepriseId()).toBeNull();
    c.cancel();
    expect(c.showForm()).toBe(false);

    vi.spyOn(window, 'confirm').mockReturnValue(true);
    c.delete(1);
    expect(equipeSrv.delete).toHaveBeenCalledWith(1);
  });

  it('ProjetsComponent : chargement, ajout, modification, suppression', async () => {
    const fixture = TestBed.createComponent(ProjetsComponent);
    const c = fixture.componentInstance;
    fixture.detectChanges();
    await fixture.whenStable();
    expect(c.projets()).toEqual(projets);

    c.openAdd();
    c.update('sujet', 'Cloud');
    fixture.detectChanges();
    c.save();
    expect(projetSrv.add).toHaveBeenCalledWith({ sujet: 'Cloud' });

    c.edit(projets[0]);
    c.save();
    expect(projetSrv.update).toHaveBeenCalled();

    vi.spyOn(window, 'confirm').mockReturnValue(true);
    c.delete(1);
    expect(projetSrv.delete).toHaveBeenCalledWith(1);
  });

  it('ProjetsDetaillesComponent : chargement, ajout avec et sans projet, suppression', async () => {
    const fixture = TestBed.createComponent(ProjetsDetaillesComponent);
    const c = fixture.componentInstance;
    fixture.detectChanges();
    await fixture.whenStable();
    expect(c.projetsDetailles()).toEqual(details);
    expect(c.projets()).toEqual(projets);

    c.openAdd();
    c.update('coutProvisoire', 250);
    fixture.detectChanges();
    c.save();
    expect(detailSrv.add).toHaveBeenCalledWith(expect.objectContaining({ coutProvisoire: 250, projet: undefined }));

    c.edit(details[0]);
    expect(c.selectedProjetId()).toBe(1);
    c.save();
    expect(detailSrv.update).toHaveBeenCalledWith(expect.objectContaining({ projet: { id: 1 } }));

    c.edit({ description: 'x', technologie: 'y', coutProvisoire: 0, dateDebut: '' });
    expect(c.selectedProjetId()).toBeNull();

    vi.spyOn(window, 'confirm').mockReturnValue(true);
    c.delete(1);
    expect(detailSrv.delete).toHaveBeenCalledWith(1);
  });
});
