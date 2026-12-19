package com.betacom.objects;

import java.util.List;

public class GenericsResponse<T, U> {

	private Boolean rc;
	private U other;
	private List<T> data;
	
	public Boolean getRc() {
		return rc;
	}
	public void setRc(Boolean rc) {
		this.rc = rc;
	}
	public U getOther() {
		return other;
	}
	public void setOther(U other) {
		this.other = other;
	}
	public List<T> getData() {
		return data;
	}
	public void setData(List<T> data) {
		this.data = data;
	}
	
	@Override
	public String toString() {
		return "GenericsResponse [rc=" + rc + ", other=" + other + ", data=" + data + "]";
	}
	
}
