package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrl.remotectrl;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 制御依頼情報の削除格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 廣瀬 直之
 */
public final class CtrlReqInfoDeleteBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CtrlReqInfoDeleteBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 制御依頼グループIDです。
     */
    private long seigyoGid = NullValueConstants.LONG_NULL;

    /**
     * 依頼状態CDです。
     */
    private int iraiStsCd = NullValueConstants.INT_NULL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CtrlReqInfoDeleteBO() {
        super();
    }

    /**
     * <p>[概 要] 制御依頼グループIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御依頼グループID
     */
    public long getSeigyoGid() {
        return seigyoGid;
    }

    /**
     * <p>[概 要] 制御依頼グループIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeigyoGid 制御依頼グループID
     */
    public void setSeigyoGid(long newSeigyoGid) {
        seigyoGid = newSeigyoGid;
    }

    /**
     * <p>[概 要] 依頼状態CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 依頼状態CD
     */
    public int getIraiStsCd() {
        return iraiStsCd;
    }

    /**
     * <p>[概 要] 依頼状態CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newIraiStsCd 依頼状態CD
     */
    public void setIraiStsCd(int newIraiStsCd) {
        iraiStsCd = newIraiStsCd;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("seigyoGid = ");
        sb.append(seigyoGid);
        sb.append(", iraiStsCd = ");
        sb.append(iraiStsCd);

        return sb.toString();

    }
}

/*
 * $Log: CtrlReqInfoDeleteBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
