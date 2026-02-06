package jp.co.ntt_f.ops.message.cs.monitoring.manyalarmmasklist.manyalarmmasklist;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 多発警報マスク解除要求電文クラスです。</p>
 * <p>[詳 細] 多発警報マスク解除の要求のためのＣＳ電文クラスです。</p>
 * <p>[備 考] 多発警報マスク解除の要求がこのクラスを通じてサーバ側へ渡されます。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 */
public class ManyAlarmMaskListCancelReqMsgBO extends AbstractManyAlarmMaskListReqMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ManyAlarmMaskListCancelReqMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 設定日時です。
     */
    private String chattSetMdt;

    /**
     * 警報内容ＣＤです。
     */
    private int keihouCd;

    /**
     * 警報種別ＣＤです。
     */
    private int keihousbtCd;

    /**
     * 警報識別ＣＤです。
     */
    private int keihoSibtCd;

    /**
     * 警報識別詳細ＣＤです。
     */
    private int keihoSistCd;

    /**
     * 監視装置ＩＤです。
     */
    private String sotiId;

    /**
     * 警報内容名称です。
     */
    private String keihouNm;

    /**
     * 警報種別名称です。
     */
    private String keihousbtNm;

    /**
     * 発生警報ＩＤです。
     */
    private String genId;

    /**
     * 対応履歴追加処理用設定日時です。
     */
    private Timestamp chattSetMdtInfo = null;

    /**
     * 発行者ブロック支店ＣＤです。
     */
    private int sitenCd = NullValueConstants.INT_NULL;

    /**
     * 手動処理フラグです。
     */
    private boolean manualProcFlag = false;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ManyAlarmMaskListCancelReqMsgBO() {
        super();
    }

    /**
     * <p>[概 要] 設定日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newChattSetMdt 設定日時
     */
    public void setChattSetMdt(String newChattSetMdt) {
        chattSetMdt = newChattSetMdt;
    }

    /**
     * <p>[概 要] 設定日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定日時
     */
    public String getChattSetMdt() {
        return chattSetMdt;
    }

    /**
     * <p>[概 要] 警報内容ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouCd 警報内容ＣＤ
     */
    public void setKeihouCd(int newKeihouCd) {
        keihouCd = newKeihouCd;
    }

    /**
     * <p>[概 要] 警報内容ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容ＣＤ
     */
    public int getKeihouCd() {
        return keihouCd;
    }

    /**
     * <p>[概 要] 警報種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtCd 警報種別ＣＤ
     */
    public void setKeihousbtCd(int newKeihousbtCd) {
        keihousbtCd = newKeihousbtCd;
    }

    /**
     * <p>[概 要] 警報種別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別ＣＤ
     */
    public int getKeihousbtCd() {
        return keihousbtCd;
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
     * <p>[概 要] 警報識別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別ＣＤ
     */
    public int getKeihoSibtCd() {
        return keihoSibtCd;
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

    /**
     * <p>[概 要] 警報識別詳細ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別詳細ＣＤ
     */
    public int getKeihoSistCd() {
        return keihoSistCd;
    }

    /**
     * <p>[概 要] 警報内容名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouNm 警報内容名称
     */
    public void setKeihouNm(String newKeihouNm) {
        keihouNm = newKeihouNm;
    }

    /**
     * <p>[概 要] 警報内容名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容名称
     */
    public String getKeihouNm() {
        return keihouNm;
    }

    /**
     * <p>[概 要] 警報種別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtNm 警報種別名称
     */
    public void setKeihousbtNm(String newKeihousbtNm) {
        keihousbtNm = newKeihousbtNm;
    }

    /**
     * <p>[概 要] 警報種別名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別名称
     */
    public String getKeihousbtNm() {
        return keihousbtNm;
    }

    /**
     * <p>[概 要] 監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId  監視装置ＩＤ
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 監視装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 発生警報ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenId 発生警報ＩＤ
     */
    public void setGenId(String newGenId) {
        genId = newGenId;
    }

    /**
     * <p>[概 要] 発生警報ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生警報ＩＤ
     */
    public String getGenId() {
        return genId;
    }

    /**
     * <p>[概 要] 設定日時(Timestamp型)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newChattSetMdtInfo 設定日時(Timestamp型)
     */
    public void setChattSetMdtInfo(Timestamp newChattSetMdtInfo) {
        chattSetMdtInfo = newChattSetMdtInfo;
    }

    /**
     * <p>[概 要] 設定日時(Timestamp型)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定日時(Timestamp形)
     */
    public Timestamp getChattSetMdtInfo() {
        return chattSetMdtInfo;
    }

    /**
     * <p>[概 要] 発行者ブロック支店ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発行者ブロック支店ＣＤ
     */
    public int getSitenCd() {
        return sitenCd;
    }

    /**
     * <p>[概 要] 発行者ブロック支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCd 発行者ブロック支店ＣＤ
     */
    public void setSitenCd(int newSitenCd) {
        sitenCd = newSitenCd;
    }

    /**
     * <p>[概 要] 手動処理フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newManualProcFlag 手動処理フラグ
     */
    public void setManualProcFlag(boolean newManualProcFlag) {
        manualProcFlag = newManualProcFlag;
    }

    /**
     * <p>[概 要] 手動処理フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 手動処理フラグ
     */
    public boolean getManualProcFlag() {
        return manualProcFlag;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());
        sb.append(", chattSetMdt = ");
        sb.append(chattSetMdt);
        sb.append(", keihouCd = ");
        sb.append(keihouCd);
        sb.append(", keihousbtCd = ");
        sb.append(keihousbtCd);
        sb.append(", keihoSibtCd = ");
        sb.append(keihoSibtCd);
        sb.append(", keihoSistCd = ");
        sb.append(keihoSistCd);
        sb.append(", keihouNm = ");
        sb.append(keihouNm);
        sb.append(", keihousbtNm = ");
        sb.append(keihousbtNm);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", genId = ");
        sb.append(genId);
        sb.append(", chattSetMdtInfo = ");
        sb.append(chattSetMdtInfo);
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        sb.append(", manualProcFlag = ");
        sb.append(manualProcFlag);

        return sb.toString();
    }

}

/*
 * $Log: ManyAlarmMaskListCancelReqMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */