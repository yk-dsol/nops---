package jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 通信異常警報（Ｍ系）情報です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public class CommTrblAlarmMSeriesBO implements IEquipInfo, IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CommTrblAlarmMSeriesBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 装置IDです。
     */
    private String divId;

    /**
     * 階層区分です。
     * ０：簡易ＲＥ
     * １：センタ接続装置
     * ２：情報転送装置
     * ３：情報転送装置ユニット
     * ４：監視装置
     */
    private int classType = NullValueConstants.INT_NULL;

    /**
     * 業務規制フラグです。
     * 警報識別詳細ＣＤが１６（業務規制）の場合、１を設定。以外は０。
     */
    private int rgltFlg = NullValueConstants.INT_NULL;

    /**
     * M系異常フラグです。
     * 発生・復旧フラグが１（発生）の場合、１を設定。以外は０。
     */
    private int mSeriesTrblFlg = NullValueConstants.INT_NULL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CommTrblAlarmMSeriesBO() {

    }


    /**
     * <p>[概 要] 階層区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 階層区分
     */
    public int getClassType() {

        return classType;
    }


    /**
     * <p>[概 要] 階層区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newClassType 階層区分
     */
    public void setClassType(int newClassType) {

        classType = newClassType;
    }


    /**
     * <p>[概 要] 装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置ID
     */
    public String getDivId() {

        return divId;
    }


    /**
     * <p>[概 要] 装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDivId 装置ID
     */
    public void setDivId(String newDivId) {

        divId = newDivId;
    }


    /**
     * <p>[概 要] 業務規制フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 業務規制フラグ
     */
    public int getRgltFlg() {

        return rgltFlg;
    }


    /**
     * <p>[概 要] 業務規制フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRgltFlg 業務規制フラグ
     */
    public void setRgltFlg(int newRgltFlg) {

        rgltFlg = newRgltFlg;
    }


    /**
     * <p>[概 要] M系異常フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return M系異常フラグ
     */
    public int getMSeriesTrblFlg() {

        return mSeriesTrblFlg;
    }


    /**
     * <p>[概 要] M系異常フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMSeriesTrblFlg M系異常フラグ
     */
    public void setMSeriesTrblFlg(int newMSeriesTrblFlg) {

        mSeriesTrblFlg = newMSeriesTrblFlg;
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
        sb.append("divId = ");
        sb.append(divId);
        sb.append(", classType = ");
        sb.append(classType);
        sb.append(", rgltFlg = ");
        sb.append(rgltFlg);
        sb.append(", mSeriesTrblFlg = ");
        sb.append(mSeriesTrblFlg);

        return sb.toString();

    }
}

/*
 * $Log: CommTrblAlarmMSeriesBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */