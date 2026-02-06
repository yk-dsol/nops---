package jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.supportalarmanalyze;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 多発警報判定ビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/06/28 CWK2-0161SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 邊 煕福
 * @author 2006/06/28 藤本 勇人 CWK2-0161SP 対応
 */
public class ManyAlarmJudgeBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ManyAlarmJudgeBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 警報ＩＤです。
     */
    private String keihoId = null;

    /**
     * 装置ＩＤです。
     */
    private String sotiId = null;

    /**
     * 端末管理ＩＤです。
     */
    private String termId = null;

    /**
     * 警報種別ＣＤです。
     */
    private int keihoSbtCd = NullValueConstants.INT_NULL;

    //CWK2-0161SP 追加開始
    /**
     * 警報識別ＣＤです。
     */
    private int keihoSibtCd = NullValueConstants.INT_NULL;

    /**
     * 警報識別詳細ＣＤです。
     */
    private int keihoSistCd = NullValueConstants.INT_NULL;

    /**
     * 警報内容ＣＤ（計測内容ＣＤ）です。
     */
    private int keihouCd = NullValueConstants.INT_NULL;
    //CWK2-0161SP 追加終了

    /**
     * 検索結果です。
     */
    private String kensakukeka = null;

    /**
     * <p>[概 要] 警報ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoId 警報ＩＤ
     */
    public void setKeihoId(String newKeihoId) {
        this.keihoId = newKeihoId;
    }

    /**
     * <p>[概 要] 警報ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報ＩＤ
     */
    public String getKeihoId() {
        return keihoId;
    }

    /**
     * <p>[概 要] 装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 装置ＩＤ
     */
    public void setSotiId(String newSotiId) {
        this.sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 装置ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置ＩＤ
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索結果
     */
    public String getKensakukeka() {
        return kensakukeka;
    }

    /**
     * <p>[概 要] 検索結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKensakukeka 検索結果
     */
    public void setKensakukeka(String newKensakukeka) {
        this.kensakukeka = newKensakukeka;
    }

    /**
     * <p>[概 要] 端末管理ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末管理ＩＤ
     */
    public String getTermId() {
        return termId;
    }

    /**
     * <p>[概 要] 端末管理ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermId 端末管理ＩＤ
     */
    public void setTermId(String newTermId) {
        this.termId = newTermId;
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
        this.keihoSbtCd = newKeihoSbtCd;
    }
    //CWK2-0161SP 追加開始
    /**
     * <p>[概 要] 警報内容ＣＤ（計測内容ＣＤ）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容ＣＤ（計測内容ＣＤ）
     */
    public int getKeihouCd() {
        return keihouCd;
    }

    /**
     * <p>[概 要] 警報内容ＣＤ（計測内容ＣＤ）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouCd 警報内容ＣＤ（計測内容ＣＤ）
     */
    public void setKeihouCd(int newKeihouCd) {
        keihouCd = newKeihouCd;
    }
    /**
     * <p>[概 要] 警報識別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別ＣＤ
     */
    public int getKeihoSibtCd() {
        return keihoSibtCd;
    }

    /**
     * <p>[概 要] 警報識別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSibtCd 警報識別ＣＤ
     */
    public void setKeihoSibtCd(int newKeihoSibtCd) {
        keihoSibtCd = newKeihoSibtCd;
    }

    /**
     * <p>[概 要] 警報識別詳細ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別詳細ＣＤ
     */
    public int getKeihoSistCd() {
        return keihoSistCd;
    }

    /**
     * <p>[概 要] 警報識別詳細ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSistCd 警報識別詳細ＣＤ
     */
    public void setKeihoSistCd(int newKeihoSistCd) {
        keihoSistCd = newKeihoSistCd;
    }
    //CWK2-0161SP 追加終了

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer("");

        sb.append(super.toString());
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", keihoId = ");
        sb.append(keihoId);
        sb.append(", termId = ");
        sb.append(termId);
        sb.append(", keihoSbtCd = ");
        sb.append(keihoSbtCd);
        //CWK2-0161SP 追加開始
        sb.append(", keihoSibtCd = ");
        sb.append(keihoSibtCd);
        sb.append(", keihoSistCd = ");
        sb.append(keihoSistCd);
        sb.append(", keihouCd = ");
        sb.append(keihouCd);
        //CWK2-0161SP 追加終了
        sb.append(", kensakukeka = ");
        sb.append(kensakukeka);

        return sb.toString();
    }

}

/*
 * $Log: ManyAlarmJudgeBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
