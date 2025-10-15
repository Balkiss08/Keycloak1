import { Injectable } from '@angular/core';
import { Pc } from '../model/pc.model';
import { Observable } from 'rxjs';
import { HttpClient, HttpHeaders } from '@angular/common/http';


const httpOptions = {
  headers: new HttpHeaders({ 'Content-Type': 'application/json' })
};


@Injectable({
  providedIn: 'root'
})
export class PcService {
  apiURL: string = 'http://localhost:8091/pcs/api/pcs/all';


  pcs!: Pc[];


  constructor(private http: HttpClient) {

  }

  listePc(): Observable<Pc[]> {
    return this.http.get<Pc[]>(this.apiURL);
  }





}