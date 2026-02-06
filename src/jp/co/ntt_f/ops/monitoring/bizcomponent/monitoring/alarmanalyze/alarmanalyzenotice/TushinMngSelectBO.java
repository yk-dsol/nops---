package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.alarmanalyzenotice;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[ŠT —v] ’ÊMˆÙíŠÇ—ŒŸõ—p‚ÌƒrƒWƒlƒXƒIƒuƒWƒFƒNƒg‚Å‚·B</p>
 * <p>[Ú ×] “Á‚É‚ ‚è‚Ü‚¹‚ñB</p>
 * <p>[”õ l] “Á‚É‚ ‚è‚Ü‚¹‚ñB</p>
 * <p>[ŠÂ ‹«] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author —é–Ø ‘å‰î
 */
final class TushinMngSelectBO implements IBusinessObject {

    /**
     * —š—ğî•ñŠi”[•Ï”‚Å‚·B
     */
    private static final String rcsid = "$Id: TushinMngSelectBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * Œx•ñ‚h‚c‚Å‚·B
     */
    private long keihoId = NullValueConstants.LONG_NULL;

    /**
     * Œx•ñ—š—ğ”­¶Œx•ñ‚h‚c‚Å‚·B
     */
    private long genKeihoId = NullValueConstants.LONG_NULL;

    /**
     * Œx•ñ—š—ğ•œ‹ŒŒx•ñ‚h‚c‚Å‚·B
     */
    private long restKeihoId = NullValueConstants.LONG_NULL;

    /**
     * <p>[ŠT —v] Œx•ñ‚h‚c‚ğ•Ô‚µ‚Ü‚·B</P>
     * <p>[Ú ×] “Á‚É‚ ‚è‚Ü‚¹‚ñB</p>
     * <p>[”õ l] “Á‚É‚ ‚è‚Ü‚¹‚ñB</p>
     * @return Œx•ñ‚h‚c
     */
    public long getKeihoId() {
        return keihoId;
    }
    /**
     * <p>[ŠT —v] Œx•ñ‚h‚c‚ğİ’è‚µ‚Ü‚·B</P>
     * <p>[Ú ×] “Á‚É‚ ‚è‚Ü‚¹‚ñB</p>
     * <p>[”õ l] “Á‚É‚ ‚è‚Ü‚¹‚ñB</p>
     * @param newKeihoId Œx•ñ‚h‚c
     */
    public void setKeihoId(long newKeihoId) {
        this.keihoId = newKeihoId;
    }

    /**
     * <p>[ŠT —v] Œx•ñ—š—ğ”­¶Œx•ñ‚h‚c‚ğ•Ô‚µ‚Ü‚·B</P>
     * <p>[Ú ×] “Á‚É‚ ‚è‚Ü‚¹‚ñB</p>
     * <p>[”õ l] “Á‚É‚ ‚è‚Ü‚¹‚ñB</p>
     * @return Œx•ñ—š—ğ”­¶Œx•ñ‚h‚c
     */
    public long getGenKeihoId() {
        return genKeihoId;
    }
    /**
     * <p>[ŠT —v] Œx•ñ—š—ğ”­¶Œx•ñ‚h‚c‚ğİ’è‚µ‚Ü‚·B</P>
     * <p>[Ú ×] “Á‚É‚ ‚è‚Ü‚¹‚ñB</p>
     * <p>[”õ l] “Á‚É‚ ‚è‚Ü‚¹‚ñB</p>
     * @param newGenKeihoId Œx•ñ—š—ğ”­¶Œx•ñ‚h‚c
     */
    public void setGenKeihoId(long newGenKeihoId) {
        this.genKeihoId = newGenKeihoId;
    }

    /**
     * <p>[ŠT —v] Œx•ñ—š—ğ•œ‹ŒŒx•ñ‚h‚c‚ğ•Ô‚µ‚Ü‚·B</P>
     * <p>[Ú ×] “Á‚É‚ ‚è‚Ü‚¹‚ñB</p>
     * <p>[”õ l] “Á‚É‚ ‚è‚Ü‚¹‚ñB</p>
     * @return Œx•ñ—š—ğ•œ‹ŒŒx•ñ‚h‚c
     */
    public long getRestKeihoId() {
        return restKeihoId;
    }
    /**
     * <p>[ŠT —v] Œx•ñ—š—ğ•œ‹ŒŒx•ñ‚h‚c‚ğİ’è‚µ‚Ü‚·B</P>
     * <p>[Ú ×] “Á‚É‚ ‚è‚Ü‚¹‚ñB</p>
     * <p>[”õ l] “Á‚É‚ ‚è‚Ü‚¹‚ñB</p>
     * @param newRestKeihoId Œx•ñ—š—ğ•œ‹ŒŒx•ñ‚h‚c
     */
    public void setRestKeihoId(long newRestKeihoId) {
        this.restKeihoId = newRestKeihoId;
    }
}

/*
 * $Log: TushinMngSelectBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
