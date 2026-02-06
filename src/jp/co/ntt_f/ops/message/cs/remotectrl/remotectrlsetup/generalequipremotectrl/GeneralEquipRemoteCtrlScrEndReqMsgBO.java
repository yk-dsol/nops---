package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] 一般設備遠隔制御画面終了要求電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public class GeneralEquipRemoteCtrlScrEndReqMsgBO extends
                AbstractGeneralEquipRemoteCtrlReqMsgBO implements
                IReqRemoteCtrlEndParamBO, IReqRegIntMeasEndParamBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GeneralEquipRemoteCtrlScrEndReqMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 定間隔計測管理IDです。
     */
    private long teikankId = NullValueConstants.LONG_NULL;

    /**
     * 遠隔制御設定IDです。
     */
    private long enkseId = NullValueConstants.LONG_NULL;

    /**
     * 要求管理IDです。
     */
    private long youkyukId = NullValueConstants.LONG_NULL;

    /**
     * 再処理フラグ
     */
    private int reProcFlg = 0;

    /**
     * 計測端子有無フラグです。
     */
    private int keisokuTansiFlg = 0;

    /**
     * 制御依頼グループＩＤです。
     */
    private long seigyoGid = NullValueConstants.LONG_NULL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public GeneralEquipRemoteCtrlScrEndReqMsgBO() {

        super();
    }


    /**
     * <p>[概 要] 再処理フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 再処理フラグ
     */
    public int getReProcFlg() {

        return reProcFlg;
    }


    /**
     * <p>[概 要] 再処理フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReProcFlg 再処理フラグ
     */
    public void setReProcFlg(int newReProcFlg) {

        reProcFlg = newReProcFlg;
    }


    /**
     * <p>[概 要] 遠隔制御設定IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔制御設定ID
     */
    public long getEnkseId() {

        return enkseId;
    }


    /**
     * <p>[概 要] 遠隔制御設定IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEnkseId 遠隔制御設定ID
     */
    public void setEnkseId(long newEnkseId) {

        enkseId = newEnkseId;
    }


    /**
     * <p>[概 要] 要求管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求管理ID
     */
    public long getYoukyukId() {

        return youkyukId;
    }


    /**
     * <p>[概 要] 要求管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYoukyukId 要求管理ID
     */
    public void setYoukyukId(long newYoukyukId) {

        youkyukId = newYoukyukId;
    }


    /**
     *
     * <p>[概 要] 定間隔計測管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測管理ID
     */
    public long getTeikankId() {

        return teikankId;
    }


    /**
     * <p>[概 要] 定間隔計測管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTeikankId 定間隔計測管理ID
     */
    public void setTeikankId(long newTeikankId) {

        teikankId = newTeikankId;
    }


    /**
     * <p>[概 要] 計測端子有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測端子有無フラグ
     */
    public int getKeisokuTansiFlg() {

        return keisokuTansiFlg;
    }


    /**
     * <p>[概 要] 計測端子有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuTansiFlg 計測端子有無フラグ
     */
    public void setKeisokuTansiFlg(int newKeisokuTansiFlg) {

        keisokuTansiFlg = newKeisokuTansiFlg;
    }


    /**
     * <p>[概 要] 制御依頼グループＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御依頼グループＩＤ
     */
    public long getSeigyoGid() {

        return seigyoGid;
    }


    /**
     * <p>[概 要] 制御依頼グループＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeigyoGid 制御依頼グループＩＤ
     */
    public void setSeigyoGid(long newSeigyoGid) {

        seigyoGid = newSeigyoGid;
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
        sb.append(", reProcFlg = ");
        sb.append(reProcFlg);
        sb.append(", enkseId = ");
        sb.append(enkseId);
        sb.append(", youkyukId = ");
        sb.append(youkyukId);
        sb.append(", teikankId = ");
        sb.append(teikankId);
        sb.append(", keisokuTansiFlg = ");
        sb.append(keisokuTansiFlg);
        sb.append(", seigyoGid = ");
        sb.append(seigyoGid);
        return sb.toString();
    }
}

/*
 * $Log: GeneralEquipRemoteCtrlScrEndReqMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */