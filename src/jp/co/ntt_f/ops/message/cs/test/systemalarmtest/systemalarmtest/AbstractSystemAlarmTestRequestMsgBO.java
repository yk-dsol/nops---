package jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] システム警報試験要求電文の抽象クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/08 v3_1-56 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 * @author 2007/11/08 原口 雅則 v3_1-56 変更
 */
public abstract class AbstractSystemAlarmTestRequestMsgBO extends AbstractCsMessage
                implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractSystemAlarmTestRequestMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * システム警報試験電文ＩＤです。
     */
    public static final String MESSAGE_ID = "BE0101";

    /**
     * 振分情報(画面初期表示処理)です。
     */
    public static final int DESISION_TYPE_P_1 = 0;

    /**
     * 振分情報(検索ボタン押下処理)です。
     */
    public static final int DESISION_TYPE_P_2 = 1;

    /**
     * 振分情報(試験実施依頼処理)です。
     */
    public static final int DESISION_TYPE_P_3 = 2;

    /**
     * 振分情報(試験結果取得処理)です。
     */
    public static final int DESISION_TYPE_P_4 = 3;

    // v3_1-56 追加開始
    /**
     * 振分情報（警報履歴取得）です。
     */
    public static final int DESISION_TYPE_P_5 = 4;
    // v3_1-56 追加終了

    /**
     * 処理結果（Ｂ系接続なし）です。
     */
    public static final String RESULT_NO_BKUPCONNECT = "0004";

    /**
     * 処理結果（情報転送装置なし）です。
     */
    public static final String RESULT_NO_XFER = "0003";

    /**
     * 処理結果（競合）です。
     */
    public static final String RESULT_CONFLCT = "0002";

    /**
     * 処理結果（通信異常）です。
     */
    public static final String RESULT_COMMTRBL = "0005";

    /**
     * 処理結果（継続）です。
     */
    public static final String RESULT_KIZOKU = "0001";

    // v3_1-56 追加開始
    /**
     * 処理結果（試験スキップ）
     */
    public static final String RESULT_SKIP = "0006";
    // v3_1-56 追加終了

    /**
     * 振分情報です。
     */
    private int desisionType;


    /**
     * <p>[概 要] 振分情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 振分情報
     */
    public int getDesisionType() {

        return desisionType;
    }


    /**
     * <p>[概 要] 振分情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDesisionType 振分情報
     */
    public void setDesisionType(int newDesisionType) {

        this.desisionType = newDesisionType;
    }


    /**
     * <p>[概 要] 応答電文のインスタンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 応答電文
     */
    public abstract AbstractSystemAlarmTestResponseMsgBO getResponseMessage();


    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのパラメータの内容を
     *            書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer(super.toString());
        // デシジョンタイプ
        sb.append(", desisionType = ");
        sb.append(desisionType);
        return sb.toString();
    }

}


/*
 * $Log: AbstractSystemAlarmTestRequestMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */