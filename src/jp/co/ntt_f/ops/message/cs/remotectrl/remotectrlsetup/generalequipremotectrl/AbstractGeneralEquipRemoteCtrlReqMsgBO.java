package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 一般設備遠隔制御要求電文の抽象クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 一般設備遠隔制御電文のDP1(分岐)を実装しています。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public abstract class AbstractGeneralEquipRemoteCtrlReqMsgBO extends AbstractCsMessage implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractGeneralEquipRemoteCtrlReqMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 起動元区分（画面初期表示）です。
     */
    public static final int STARTKBN_SCRINITDISP = 1;

    /**
     * 起動元区分（実行ボタン押下）です。
     */
    public static final int STARTKBN_ACTBUTTONPUSH = 2;

    /**
     * 起動元区分（定間隔計測取得常駐）です。
     */
    public static final int STARTKBN_REGINTMEASGETSTATION = 3;

    /**
     * 電文ＩＤ(一般設備遠隔制御)です。
     */
    public static final String MESSAGE_ID = "BD0301";

    /**
     * P1(プロセッサ1)の処理へ分岐します。
     * 画面初期表示制御処理
     */
    public static final int DESISION_TYPE_P_1 = 0;

    /**
     * P2(プロセッサ2)の処理へ分岐します。
     * 一般設備実行ボタン押下制御処理
     */
    public static final int DESISION_TYPE_P_2 = 1;

    /**
     * P3(プロセッサ3)の処理へ分岐します。
     * 定間隔計測取得常駐制御処理
     */
    public static final int DESISION_TYPE_P_3 = 2;

    /**
     * P4(プロセッサ4)の処理へ分岐します。
     * 警報履歴取得常駐制御処理
     */
    public static final int DESISION_TYPE_P_4 = 3;

    /**
     * P5(プロセッサ5)の処理へ分岐します。
     * 一般設備遠隔制御画面終了制御処理
     */
    public static final int DESISION_TYPE_P_5 = 4;

    /**
     * 一般設備遠隔制御のDP1(デシジョンポイント１)の分岐タイプです。
     */
    private int desisionType;

    /**
     * 画面IDです。
     */
    private String gamenId;


    /**
     * <p>[概 要] 一般設備遠隔制御のDP1(デシジョンポイント１)の分岐タイプを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return DP1の分岐タイプ
     */
    public int getDesisionType() {

        return desisionType;
    }


    /**
     * <p>[概 要] 一般設備遠隔制御のDP1(デシジョンポイント１)の分岐タイプを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDesisionType DP1の分岐タイプ
     */
    public void setDesisionType(int newDesisionType) {

        desisionType = newDesisionType;
    }


    /**
     * <p>[概 要] 画面IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面ID
     */
    public String getGamenId() {

        return gamenId;
    }


    /**
     * <p>[概 要] 画面IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGamenId 画面ID
     */
    public void setGamenId(String newGamenId) {

        gamenId = newGamenId;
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
        sb.append(", desisionType = ");
        sb.append(desisionType);
        sb.append(", gamenId = ");
        sb.append(gamenId);

        return sb.toString();
    }
}

/*
 * $Log: AbstractGeneralEquipRemoteCtrlReqMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */