package jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.common;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 対応基本ＩＤ取得用ＢＯです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 */
public class SupportBasicIdGetBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportBasicIdGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 対応優先度
     */
    private int taiouYusendo = NullValueConstants.INT_NULL;

    /**
     * ビルＩＤです。
     */
    private String billId = null;

    /**
     * 装置ＩＤです。
     */
    private String sotiId = null;

    /**
     * 警報種別ＣＤです。
     */
    private int keihoSbtCd = NullValueConstants.INT_NULL;

    /**
     * 警報発生日です。
     */
    private Timestamp hatuDt = null;

    /**
     * <p>[概 要] ビルＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルＩＤ
     */
    public void setBillId(String newBillId) {
        billId = newBillId;
    }

    /**
     * <p>[概 要] 警報発生日を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報発生日
     */
    public Timestamp getHatuDt() {
        return hatuDt;
    }
    /**
     * <p>[概 要] 警報発生日を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHatuDt 警報発生日
     */
    public void setHatuDt(Timestamp newHatuDt) {
        hatuDt = newHatuDt;
    }

    /**
     * <p>[概 要] 装置IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置ID
     */
    public String getSotiId() {
        return sotiId;
    }
    /**
     * <p>[概 要] 装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ID
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }
    /**
     * <p>[概 要] 警報種別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別ＣＤ
     */
    public int getKeihoSbtCd() {
        return keihoSbtCd;
    }
    /**
     * <p>[概 要] 警報種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSbtCd 警報種別ＣＤ
     */
    public void setKeihoSbtCd(int newKeihoSbtCd) {
        keihoSbtCd = newKeihoSbtCd;
    }
    /**
     * <p>[概 要] 対応優先度CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応優先度CD
     */
    public int getTaiouYusendo() {
        return taiouYusendo;
    }
    /**
     * <p>[概 要] 対応優先度CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouYusendo 対応優先度
     */
    public void setTaiouYusendo(int newTaiouYusendo) {
        taiouYusendo = newTaiouYusendo;
    }
}

/*
 * $Log: SupportBasicIdGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */