package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.equipstatsel;

import java.math.BigDecimal;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] スナップグループ管理の取得の１レコードを表すクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public class SnapGroupManageSrchRsltBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SnapGroupManageSrchRsltBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * スナップグループ管理ＩＤです。
     */
    private long snapGId;

    /**
     * スナップ種別です。
     */
    private String snapSbt;

    /**
     * コード名称です。
     */
    private String codePropNm;

    /**
     * 組織アカウント名称です。
     */
    private String strNm;

    /**
     * ユーザ名称です。
     */
    private String userNm;

    /**
     * 記録日時です。
     */
    private String kirokuMdt;

    /**
     * 削除対象フラグです。
     */
    private int delTaishoFlg;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SnapGroupManageSrchRsltBO() {

    }


    /**
     * <p>[概 要] スナップグループ管理ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return スナップグループ管理ＩＤ
     */
    public long getSnapGId() {

        return snapGId;
    }


    /**
     * <p>[概 要] スナップ種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return スナップ種別
     */
    public String getSnapSbt() {

        return snapSbt;
    }


    /**
     * <p>[概 要] コード名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return コード名称
     */
    public String getCodePropNm() {

        return codePropNm;
    }


    /**
     * <p>[概 要] 組織アカウント名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 組織アカウント名称
     */
    public String getStrNm() {

        return strNm;
    }


    /**
     * <p>[概 要] ユーザ名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ名称
     */
    public String getUserNm() {

        return userNm;
    }


    /**
     * <p>[概 要] 記録日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 記録日時
     */
    public String getKirokuMdt() {

        return kirokuMdt;
    }


    /**
     * <p>[概 要] 削除対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 削除対象フラグ
     */
    public int getDelTaishoFlg() {

        return delTaishoFlg;
    }


    /**
     * <p>[概 要] スナップグループ管理ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSnapGId スナップグループ管理ＩＤ
     */
    public void setSnapGId(BigDecimal newSnapGId) {

        if (newSnapGId != null) {
            this.snapGId = newSnapGId.longValue();
        } else {
            this.snapGId = NullValueConstants.LONG_NULL;

        }

    }


    /**
     * <p>[概 要] スナップ種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSnapSbt スナップ種別
     */
    public void setSnapSbt(String newSnapSbt) {

        this.snapSbt = newSnapSbt;
    }


    /**
     * <p>[概 要] コード名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCodePropNm コード名称
     */
    public void setCodePropNm(String newCodePropNm) {

        this.codePropNm = newCodePropNm;
    }


    /**
     * <p>[概 要] 組織アカウント名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStrNm 組織アカウント名称
     */
    public void setStrNm(String newStrNm) {

        this.strNm = newStrNm;
    }


    /**
     * <p>[概 要] ユーザ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserNm ユーザ名称
     */
    public void setUserNm(String newUserNm) {

        this.userNm = newUserNm;
    }


    /**
     * <p>[概 要] 記録日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKirokuMdt 記録日時
     */
    public void setKirokuMdt(String newKirokuMdt) {

        this.kirokuMdt = newKirokuMdt;
    }


    /**
     * <p>[概 要] 削除対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDelTaishoFlg 削除対象フラグ
     */
    public void setDelTaishoFlg(BigDecimal newDelTaishoFlg) {

        if (newDelTaishoFlg != null) {
            this.delTaishoFlg = newDelTaishoFlg.intValue();
        } else {
            this.delTaishoFlg = NullValueConstants.INT_NULL;
        }
    }


    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのレコードの内容を
     *            書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        // スナップグループ管理ＩＤ
        sb.append("snapGId = ");
        sb.append(snapGId);
        // スナップ種別
        sb.append(", snapSbt = ");
        sb.append(snapSbt);
        // コード名称
        sb.append(", codePropNm = ");
        sb.append(codePropNm);
        // 組織アカウント名称
        sb.append(", strNm = ");
        sb.append(strNm);
        // ユーザ名称
        sb.append(", userNm = ");
        sb.append(userNm);
        // 記録日時
        sb.append(", kirokuMdt = ");
        sb.append(kirokuMdt);
        // 削除対象フラグ
        sb.append(", delTaishoFlg = ");
        sb.append(delTaishoFlg);

        return new String(sb);
    }
}


/*
 * $Log: SnapGroupManageSrchRsltBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */