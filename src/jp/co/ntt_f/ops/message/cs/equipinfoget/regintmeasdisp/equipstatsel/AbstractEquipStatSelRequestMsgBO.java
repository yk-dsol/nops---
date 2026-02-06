package jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatsel;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 設備状態選択要求電文の抽象クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 設備状態選択電文のDP1(分岐)を実装しています。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public abstract class AbstractEquipStatSelRequestMsgBO extends AbstractCsMessage
                implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractEquipStatSelRequestMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 設備状態選択電文ＩＤです。
     */
    public static final String MESSAGE_ID = "BC0201";

    /**
     * P1(プロセッサ1)の処理へ分岐します。
     * 初期情報取得制御処理
     */
    public static final int DESISION_TYPE_P_1 = 0;

    /**
     * P2(プロセッサ2)の処理へ分岐します。
     * 削除対象フラグ更新制御処理
     */
    public static final int DESISION_TYPE_P_2 = 1;

    /**
     * 設備状態選択のDP1(デシジョンポイント１)の分岐タイプです。
     */
    private int desisionType;


    /**
     * <p>[概 要] 設備状態選択のDP1(デシジョンポイント１)の分岐タイプを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return DP1の分岐タイプ
     */
    public int getDesisionType() {

        return desisionType;
    }


    /**
     * <p>[概 要] 設備状態選択のDP1(デシジョンポイント１)の分岐タイプを設定します。</p>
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
    public abstract AbstractEquipStatSelResponseMsgBO getResponseMessage();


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
 * $Log: AbstractEquipStatSelRequestMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */