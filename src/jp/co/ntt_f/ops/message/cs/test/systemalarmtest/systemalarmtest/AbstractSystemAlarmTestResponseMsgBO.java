package jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] システム警報試験応答電文の抽象クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public abstract class AbstractSystemAlarmTestResponseMsgBO extends AbstractCsMessage implements
                IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractSystemAlarmTestResponseMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 要求電文
     */
    public AbstractSystemAlarmTestResponseMsgBO(AbstractCsMessage requestMessage) {

        super(requestMessage);
    }

}

/*
 * $Log: AbstractSystemAlarmTestResponseMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */