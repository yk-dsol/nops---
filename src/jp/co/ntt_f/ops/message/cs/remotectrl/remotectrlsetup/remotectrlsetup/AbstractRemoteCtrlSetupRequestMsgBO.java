package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 遠隔制御設定要求電文の抽象クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 遠隔制御設定電文のDP1(分岐)を実装しています。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public abstract class AbstractRemoteCtrlSetupRequestMsgBO extends
                AbstractCsMessage implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractRemoteCtrlSetupRequestMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 遠隔制御設定電文ＩＤです。
     */
    public static final String MESSAGE_ID = "BD0201";

    /**
     * P1(プロセッサ1)の処理へ分岐します。
     * 検索ボタン押下制御処理
     */
    public static final int DESISION_TYPE_P_1 = 0;

    /**
     * P2(プロセッサ1)の処理へ分岐します。
     * 入力履歴ボタン押下制御処理
     */
    public static final int DESISION_TYPE_P_2 = 1;

    /**
     * P3(プロセッサ1)の処理へ分岐します。
     * ドロップダウンリスト選択変更制御処理
     */
    public static final int DESISION_TYPE_P_3 = 2;

    /**
     * 遠隔制御設定のDP1(デシジョンポイント１)の分岐タイプです。
     */
    private int desisionType;


    /**
     * <p>[概 要] 遠隔制御設定のDP1(デシジョンポイント１)の分岐タイプを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return DP1の分岐タイプ
     */
    public int getDesisionType() {

        return desisionType;
    }


    /**
     * <p>[概 要] 遠隔制御設定のDP1(デシジョンポイント１)の分岐タイプを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDesisionType DP1の分岐タイプ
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
    public abstract AbstractRemoteCtrlSetupResponseMsgBO getResponseMessage();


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


    /**
     * <p>[概 要] オブジェクトの配列の文字列表現を作成しそれを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param valuename オブジェクトの配列名
     * @param obj オブジェクトの配列
     * @return オブジェクトの配列の文字列表現
     */
    protected static String arrayToString(String valuename, Object[] obj) {

        return AbstractRemoteCtrlSetupResponseMsgBO.arrayToString(valuename,
                        obj);
    }


    /**
     * <p>[概 要] int 配列の文字列表現を作成しそれを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param valuename int 配列名
     * @param intarray int 配列
     * @return int 配列の文字列表現
     */
    protected static String arrayToString(String valuename, int[] intarray) {

        return AbstractRemoteCtrlSetupResponseMsgBO.arrayToString(valuename,
                        intarray);
    }


    /**
     * <p>[概 要] java.lang.String 配列の文字列表現を作成しそれを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param valuename int 配列名
     * @param array java.lang.String 配列
     * @return int 配列の文字列表現
     */
    protected static String arrayToString(String valuename, String[] array) {

        return AbstractRemoteCtrlSetupResponseMsgBO.arrayToString(valuename,
                        array);
    }
}

/*
 * $Log: AbstractRemoteCtrlSetupRequestMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */