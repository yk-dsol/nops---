package jp.co.ntt_f.ops.message.cs.monitoring.powerfailmonitor.powerfailconfirm;

import java.util.List;
import java.util.ArrayList;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 停電確認情報です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/16 v2_2-18 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/16 松宮 亜希 初版
 */
public class PowerfailConfirmBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailConfirmBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ビルＩＤです。
     */
    private String billId = null;

    /**
     * 監視装置ＩＤです。
     */
    private String sotiId = null;

    /**
     * 初回発生警報ＩＤです。
     */
    private long syoTkeihoHatId = NullValueConstants.LONG_NULL;

    /**
     * 初回復旧警報ＩＤです。
     */
    private long syoTkeihoFukId = NullValueConstants.LONG_NULL;

    /**
     * 最新発生警報ＩＤです。
     */
    private long saiTkeihoHatId = NullValueConstants.LONG_NULL;

    /**
     * 最新復旧警報ＩＤです。
     */
    private long saiTkeihoFukId = NullValueConstants.LONG_NULL;

    /**
     * 停電確認詳細情報です。
     */
    private List powerfailConfirmDetailList = new ArrayList();

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PowerfailConfirmBO() {
    }

    /**
     * <p>[概 要] ビルＩＤを返します。</p>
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
     * <p>[概 要] 監視装置ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ＩＤ
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 初回発生警報ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初回発生警報ＩＤ
     */
    public long getSyoTkeihoHatId() {
        return syoTkeihoHatId;
    }

    /**
     * <p>[概 要] 初回発生警報ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSyoTkeihoHatId 初回発生警報ＩＤ
     */
    public void setSyoTkeihoHatId(long newSyoTkeihoHatId) {
        syoTkeihoHatId = newSyoTkeihoHatId;
    }

    /**
     * <p>[概 要] 初回復旧警報ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初回復旧警報ＩＤ
     */
    public long getSyoTkeihoFukId() {
        return syoTkeihoFukId;
    }

    /**
     * <p>[概 要] 初回復旧警報ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSyoTkeihoFukId 初回復旧警報ＩＤ
     */
    public void setSyoTkeihoFukId(long newSyoTkeihoFukId) {
        syoTkeihoFukId = newSyoTkeihoFukId;
    }

    /**
     * <p>[概 要] 最新発生警報ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新発生警報ＩＤ
     */
    public long getSaiTkeihoHatId() {
        return saiTkeihoHatId;
    }

    /**
     * <p>[概 要] 最新発生警報ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSaiTkeihoHatId 最新発生警報ＩＤ
     */
    public void setSaiTkeihoHatId(long newSaiTkeihoHatId) {
        saiTkeihoHatId = newSaiTkeihoHatId;
    }

    /**
     * <p>[概 要] 最新復旧警報ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新復旧警報ＩＤ
     */
    public long getSaiTkeihoFukId() {
        return saiTkeihoFukId;
    }

    /**
     * <p>[概 要] 最新復旧警報ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSaiTkeihoFukId 最新復旧警報ＩＤ
     */
    public void setSaiTkeihoFukId(long newSaiTkeihoFukId) {
        saiTkeihoFukId = newSaiTkeihoFukId;
    }

    /**
     * <p>[概 要] 停電確認詳細情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電確認詳細情報
     */
    public List getPowerfailConfirmDetailList() {
        return powerfailConfirmDetailList;
    }

    /**
     * <p>[概 要] 停電確認詳細情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPowerfailConfirmDetailList 停電確認詳細情報
     */
    public void setPowerfailConfirmDetailList(List newPowerfailConfirmDetailList) {
        powerfailConfirmDetailList = newPowerfailConfirmDetailList;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのパラメータの内容を
     *            書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        // ビルＩＤ
        sb.append("billId = ");
        sb.append(billId);
        // 監視装置ＩＤ
        sb.append(", sotiId = ");
        sb.append(sotiId);
        // 初回発生警報ＩＤ
        sb.append(", syoTkeihoHatId = ");
        sb.append(syoTkeihoHatId);
        // 初回復旧警報ＩＤ
        sb.append(", syoTkeihoFukId = ");
        sb.append(syoTkeihoFukId);
        // 最新発生警報ＩＤ
        sb.append(", saiTkeihoHatId = ");
        sb.append(saiTkeihoHatId);
        // 最新復旧警報ＩＤ
        sb.append(", saiTkeihoFukId = ");
        sb.append(saiTkeihoFukId);
        // 停電確認詳細情報
        sb.append(", powerfailConfirmDetailList = {");
        int count = powerfailConfirmDetailList.size();
        for (int i = 0; i < count; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[" + i + "] = ");
            sb.append("{");
            sb.append(powerfailConfirmDetailList.get(i).toString());
            sb.append("}");
        }
        sb.append("}");

        return sb.toString();
    }

}

/*
 * $Log: PowerfailConfirmBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
