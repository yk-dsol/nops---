package jp.co.ntt_f.ops.operation.bizcomponent.test.systemalarmtest.systemalarmtest;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.InfoTransEquipInfoBO;


/**
 * <p>[概 要] 情報転送装置情報検索結果格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public final class InfoTransEquipInfoSrchRsltBO  implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InfoTransEquipInfoSrchRsltBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 情報転送装置情報です。
     */
    private InfoTransEquipInfoBO infoTransEquipInfoBO = null;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public InfoTransEquipInfoSrchRsltBO() {

    }


    /**
     * <p>[概 要] 情報転送装置情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置情報
     */
    public InfoTransEquipInfoBO getInfoTransEquipInfoBO() {

        return infoTransEquipInfoBO;
    }


    /**
     * <p>[概 要] 情報転送装置情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInfoTransEquipInfoBO 情報転送装置情報
     */
    public void setInfoTransEquipInfoBO(InfoTransEquipInfoBO newInfoTransEquipInfoBO) {

        infoTransEquipInfoBO = newInfoTransEquipInfoBO;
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
        sb.append("infoTransEquipInfoBO = ");
        sb.append(infoTransEquipInfoBO);

        return sb.toString();
    }
}

/*
 * $Log: InfoTransEquipInfoSrchRsltBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */