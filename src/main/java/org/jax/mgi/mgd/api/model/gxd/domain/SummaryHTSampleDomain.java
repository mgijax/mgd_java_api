package org.jax.mgi.mgd.api.model.gxd.domain;

import org.jax.mgi.mgd.api.model.BaseDomain;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class SummaryHTSampleDomain extends BaseDomain {

	private String sampleKey;
	private String experimentID;
	private String name;
	private String age;
	private String stage;
	private String structure;
	private String cellType;
	private String note;
}
