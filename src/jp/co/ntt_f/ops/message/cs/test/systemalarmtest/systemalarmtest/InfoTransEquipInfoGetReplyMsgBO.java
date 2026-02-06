package jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 情報転送装置情報取得応答電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public final class InfoTransEquipInfoGetReplyMsgBO extends AbstractSystemAlarmTestResponseMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InfoTransEquipInfoGetReplyMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * サービスセンタ情報です。
     */
    private ServcntInfoBO servcntInfoBO = null;

    /**
     * 情報転送装置情報件数です。
     */
    private int infoTransEquipInfoNum = NullValueConstants.INT_NULL;

    /**
     * 情報転送装置情報です。
     */
    private InfoTransEquipInfoBO[] infoTransEquipInfoBO = null;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 要求電文
     */
    InfoTransEquipInfoGetReplyMsgBO(AbstractCsMessage requestMessage) {

        super(requestMessage);

    }


    /**
     * <p>[概 要] サービスセンタ情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ情報
     */
    public ServcntInfoBO getServcntInfoBO() {

        return servcntInfoBO;
    }


    /**
     * <p>[概 要] サービスセンタ情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newServcntInfoBO サービスセンタ情報
     */
    public void setServcntInfoBO(ServcntInfoBO newServcntInfoBO) {

        servcntInfoBO = newServcntInfoBO;
    }


    /**
     * <p>[概 要] 情報転送装置情報件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置情報件数
     */
    public int getInfoTransEquipInfoNum() {

        return infoTransEquipInfoNum;
    }


    /**
     * <p>[概 要] 情報転送装置情報件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInfoTransEquipInfoNum 情報転送装置情報件数
     */
    public void setInfoTransEquipInfoNum(int newInfoTransEquipInfoNum) {

        infoTransEquipInfoNum = newInfoTransEquipInfoNum;
    }


    /**
     * <p>[概 要] 情報転送装置情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置情報
     */
    public InfoTransEquipInfoBO[] getInfoTransEquipInfoBO() {

        return infoTransEquipInfoBO;
    }


    /**
     * <p>[概 要] 情報転送装置情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInfoTransEquipInfoBO 情報転送装置情報
     */
    public void setInfoTransEquipInfoBO(InfoTransEquipInfoBO[] newInfoTransEquipInfoBO) {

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

        StringBuffer sb = new StringBuffer(super.toString());
        sb.append(", servcntInfoBO = ");
        sb.append(servcntInfoBO);
        sb.append(", infoTransEquipInfoNum = ");
        sb.append(infoTransEquipInfoNum);
        if (infoTransEquipInfoBO != null) {
            for (int i = 0; i < infoTransEquipInfoBO.length; i++) {
                sb.append(", infoTransEquipInfoBO[");
                sb.append(i);
                sb.append("] = ");
                sb.append(infoTransEquipInfoBO[i]);
            }
        } else {
            sb.append(", infoTransEquipInfoBO[] =");
            sb.append(infoTransEquipInfoBO);
        }

        return sb.toString();
    }
}

/*
 * $Log: InfoTransEquipInfoGetReplyMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */