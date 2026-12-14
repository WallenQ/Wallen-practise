package com.wallen.practise.nettypro.netty.heartbeat;

import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.handler.timeout.IdleStateEvent;

/**
 * @Author qianwenlong
 * @Date 2026/12/14 15:05
 */
public class MyServerHandler extends ChannelInboundHandlerAdapter {
    @Override
    public void userEventTriggered(ChannelHandlerContext ctx, Object evt) throws Exception {
        //super.userEventTriggered(ctx, evt);
        if (evt instanceof IdleStateEvent) {
            IdleStateEvent event = (IdleStateEvent) evt;
            String eventType = null;
            switch (event.state()) {
                case READER_IDLE -> {
                    eventType = "读空闲";
                    break;
                }
                case WRITER_IDLE -> {
                    eventType = "写空闲";
                    break;
                }
                case ALL_IDLE -> {
                    eventType = "读写空闲";
                    break;
                }
            }
            System.out.println(ctx.channel().remoteAddress() + "---超时时间---" + eventType);

            System.out.println("继续处理其他逻辑...");
        }
    }
}
