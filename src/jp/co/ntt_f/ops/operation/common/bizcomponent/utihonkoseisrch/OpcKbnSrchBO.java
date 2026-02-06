package jp.co.ntt_f.ops.operation.common.bizcomponent.utihonkoseisrch;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[ŠT —v] “Œ¼‚n‚o‚b¯•Ê‚b‚cŒŸõğŒŠi”[ƒNƒ‰ƒX‚Å‚·B</p>
 * <p>[Ú ×] “Á‚É‚ ‚è‚Ü‚¹‚ñB</p>
 * <p>[”õ l] “Á‚É‚ ‚è‚Ü‚¹‚ñB</p>
 * <p>[ŠÂ ‹«] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author ˆÉ“¡ ³Œ°
 */
public final class OpcKbnSrchBO implements IBusinessObject {

    /**
     * —š—ğî•ñŠi”[•Ï”‚Å‚·B
     */
    private static final String rcsid = "$Id: OpcKbnSrchBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * Œ§ˆæx“X‚b‚c‚Å‚·B
     */
    private int eigyoCd = NullValueConstants.INT_NULL;


    /**
     * <p>[ŠT —v] ƒRƒ“ƒXƒgƒ‰ƒNƒ^‚Å‚·B </p>
     * <p>[Ú ×] “Á‚É‚ ‚è‚Ü‚¹‚ñB</p>
     * <p>[”õ l] “Á‚É‚ ‚è‚Ü‚¹‚ñB</p>
     */
    public OpcKbnSrchBO() {

    }


    /**
     * <p>[ŠT —v] Œ§ˆæx“X‚b‚c‚ğİ’è‚µ‚Ü‚·B</p>
     * <p>[Ú ×] “Á‚É‚ ‚è‚Ü‚¹‚ñB</p>
     * <p>[”õ l] “Á‚É‚ ‚è‚Ü‚¹‚ñB</p>
     * @param newEigyoCd Œ§ˆæx“X‚b‚c
     */
    public void setEigyoCd(int newEigyoCd) {

        this.eigyoCd = newEigyoCd;
    }


    /**
     * <p>[ŠT —v] Œ§ˆæx“X‚b‚c‚ğ•Ô‚µ‚Ü‚·B</p>
     * <p>[Ú ×] “Á‚É‚ ‚è‚Ü‚¹‚ñB</p>
     * <p>[”õ l] “Á‚É‚ ‚è‚Ü‚¹‚ñB</p>
     * @return Œ§ˆæx“X‚b‚c
     */
    public int getEigyoCd() {

        return eigyoCd;
    }

}

/*
 * $Log: OpcKbnSrchBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */

