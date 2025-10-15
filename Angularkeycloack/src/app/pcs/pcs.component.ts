import { Component, OnInit } from '@angular/core';
import { Pc } from '../model/pc.model';
import { CommonModule } from '@angular/common';
import { PcService } from '../services/pc.service';

@Component({
  selector: 'app-pcs',
  imports: [CommonModule],
  templateUrl: './pcs.component.html',
  styleUrl: './pcs.component.css'
})
export class PcsComponent implements OnInit {

  pcs!: Pc[];

  constructor(private pcService: PcService) {

  }


  ngOnInit(): void {

    this.chargerPcs();
  }

  chargerPcs() {
    this.pcService.listePc().subscribe(pccs => {
      console.log(pccs);
      this.pcs = pccs;
    });
  }





}
