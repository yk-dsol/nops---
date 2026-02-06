package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 「ＭＡＣＳ空調遠隔制御」要求電文の抽象クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] ＭＡＣＳ空調遠隔制御電文のDP1(分岐)を実装しています。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 */
public abstract class AbstractMACSAirconRemoteCtrlRequestMsgBO extends AbstractCsMessage
                implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractMACSAirconRemoteCtrlRequestMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 画面ＩＤ（ＭＡＣＳ空調遠隔制御）です。
     */
    public static final String SCREEN_ID = "D010600";

    /**
     * 電文ＩＤ（ＭＡＣＳ空調遠隔制御）です。
     */
    public static final String MESSAGE_ID = "BD0401";

    /**
     * P1(プロセッサ1)の処理へ分岐します。
     * 初期画面表示処理
     */
    public static final int DESISION_TYPE_P_1 = 0;

    /**
     * P2(プロセッサ2)の処理へ分岐します。
     * 実行ボタン押下処理
     */
    public static final int DESISION_TYPE_P_2 = 1;

    /**
     * P3(プロセッサ3)の処理へ分岐します。
     * 運転状態取得常駐処理
     */
    public static final int DESISION_TYPE_P_3 = 2;

    /**
     * P4(プロセッサ4)の処理へ分岐します。
     * ＭＡＣＳ空調温度設定設定値取得常駐処理
     */
    public static final int DESISION_TYPE_P_4 = 3;

    /**
     * P5(プロセッサ5)の処理へ分岐します。
     * 画面終了処理
     */
    public static final int DESISION_TYPE_P_5 = 4;

    /**
     * 起動元区分（初期画面表示処理）です。
     */
    public static final int STARTKBN_INITSCRDISP = 0;

    /**
     * 起動元区分（実行ボタン押下処理）です。
     */
    public static final int STARTKBN_ACTBUTTONPUSH = 1;

    /**
     * 起動元区分（運転状態取得常駐処理）です。
     */
    public static final int STARTKBN_OPESTATGETSTATION = 2;

    /**
     * 起動元区分（温度設定設定値取得常駐処理）です。
     */
    public static final int STARTKBN_TEMPTSETUPVALSTATION = 3;

    /**
     * 起動元区分（画面終了処理）です。
     */
    public static final int STARTKBN_SCREND = 4;

    /**
     * 起動元区分（保守支援開始）です。
     */
    public static final int STARTKBN_MAINTESUPPORTSTART = 5;

    /**
     * 起動元区分（保守支援開始以外）です。
     */
    public static final int STARTKBN_NOTMAINTESUPPORTSTART = 6;

    /**
     * 起動元区分（保守支援Ｗｅｂ起動受付）です。
     */
    public static final int STARTKBN_MAINTESUPPORTACCEPT = 7;

    /**
     * 起動元区分（遠隔制御終了）です。
     */
    public static final int STARTKBN_REMOTECTRLEND = 8;

    /**
     * 起動元区分（遠隔制御開始）です。
     */
    public static final int STARTKBN_REMOTECTRLSTART = 9;

    /**
     * 起動元区分（ＭＡＣＳⅣ空調設備用遠隔制御）です。
     */
    public static final int STARTKBN_AIRCONEQUIPREMOTECTRL = 10;

    /**
     * 起動元区分（ＭＡＣＳ空調設備用温度設定値変更）です。
     */
    public static final int STARTKBN_AIRCONEQUIPTEMPTSETUPVALCHG = 12;

    /**
     * 起動元区分（温度設定値取得終了）です。
     */
    public static final int STARTKBN_TEMPTSETUPVALGETEND = 13;

    /**
     * 起動元区分（保守受付温度設定値取得終了要求処理）です。
     */
    public static final int STARTKBN_MAINTE_TEMPTSETUP_END = 14;

    /**
     * ＭＡＣＳ空調遠隔制御のDP1(デシジョンポイント１)の分岐タイプです。
     */
    private int desisionType = NullValueConstants.INT_NULL;

    /**
     * 起動元区分です。
     */
    private int startKbn = NullValueConstants.INT_NULL;


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] ＭＡＣＳ空調遠隔制御のDP1(デシジョンポイント１)の分岐タイプを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return DP1の分岐タイプ
     */
    public int getDesisionType() {

        return desisionType;
    }


    /**
     * <p>[概 要] ＭＡＣＳ空調遠隔制御のDP1(デシジョンポイント１)の分岐タイプを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDesisionType DP1の分岐タイプ
     */
    public void setDesisionType(int newDesisionType) {

        this.desisionType = newDesisionType;
    }


    /**
     * <p>[概 要] 起動元区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 起動元区分
     */
    public int getStartKbn() {

        return startKbn;
    }


    /**
     * <p>[概 要] 起動元区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStartKbn 起動元区分
     */
    public void setStartKbn(int newStartKbn) {

        this.startKbn = newStartKbn;
    }


    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのパラメータの内容を
     *            書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer(super.toString());
        sb.append(", desisionType = ");
        sb.append(desisionType);
        sb.append(", startKbn = ");
        sb.append(startKbn);
        return sb.toString();
    }
}
/*
 * $Log: AbstractMACSAirconRemoteCtrlRequestMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */