package jp.co.ntt_f.ops.client.operation.remotectrl.remotectrlsetup.remotectrlsetup;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] 遠隔制御設定画面画面起動時の受取パラメータクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public final class RemoteCtrlSetupReceParamCP implements IRemoteCtrlSetupReceParamCP {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteCtrlSetupReceParamCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 東西ＯＰＣ識別ＣＤです。
     */
    private int opssbtCd = NullValueConstants.INT_NULL;

    /**
     * 制御用ユーザＩＤです。
     */
    private String ctrlUserId;

    /**
     * 制御用会社名称です。
     */
    private String ctrlCompNm;

    /**
     * 制御用部署名称です。
     */
    private String ctrlUserBumnNm;

    /**
     * 制御用担当者名称です。
     */
    private String ctrlUserNm;


    /**
     * <p>[概 要] 制御用会社名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御用会社名称
     */
    public String getCtrlCompNm() {

        return ctrlCompNm;
    }


    /**
     * <p>[概 要] 制御用部署名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御用部署名称
     */
    public String getCtrlUserBumnNm() {

        return ctrlUserBumnNm;
    }


    /**
     * <p>[概 要] 制御用ユーザＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御用ユーザＩＤ
     */
    public String getCtrlUserId() {

        return ctrlUserId;
    }


    /**
     * <p>[概 要] 制御用担当者名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御用担当者名称
     */
    public String getCtrlUserNm() {

        return ctrlUserNm;
    }


    /**
     * <p>[概 要] 東西ＯＰＣ識別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西ＯＰＣ識別ＣＤ
     */
    public int getOpssbtCd() {

        return opssbtCd;
    }


    /**
     * <p>[概 要] 制御用会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramCtrlCompNm 制御用会社名称
     */
    public void setCtrlCompNm(String paramCtrlCompNm) {

        this.ctrlCompNm = paramCtrlCompNm;
    }


    /**
     * <p>[概 要] 制御用部署名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramCtrlUserBumnNm 制御用部署名称
     */
    public void setCtrlUserBumnNm(String paramCtrlUserBumnNm) {

        this.ctrlUserBumnNm = paramCtrlUserBumnNm;
    }


    /**
     * <p>[概 要] 制御用ユーザＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramCtrlUserId 制御用ユーザＩＤ
     */
    public void setCtrlUserId(String paramCtrlUserId) {

        this.ctrlUserId = paramCtrlUserId;
    }


    /**
     * <p>[概 要] 制御用担当者名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramCtrlUserNm 制御用担当者名称
     */
    public void setCtrlUserNm(String paramCtrlUserNm) {

        this.ctrlUserNm = paramCtrlUserNm;
    }


    /**
     * <p>[概 要] 東西ＯＰＣ識別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramOpssbtCd 東西ＯＰＣ識別ＣＤ
     */
    public void setOpssbtCd(int paramOpssbtCd) {

        this.opssbtCd = paramOpssbtCd;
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
        sb.append("opssbtCd = ");
        sb.append(opssbtCd);
        sb.append(", ctrlUserId = ");
        sb.append(ctrlUserId);
        sb.append(", ctrlCompNm = ");
        sb.append(ctrlCompNm);
        sb.append(", ctrlUserBumnNm = ");
        sb.append(ctrlUserBumnNm);
        sb.append(", ctrlUserNm = ");
        sb.append(ctrlUserNm);

        return sb.toString();
    }
}


/*
 * $Log: RemoteCtrlSetupReceParamCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */